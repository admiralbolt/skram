#!/usr/bin/env python3
"""Recolor original/authorized images using a palette extracted from a reference image."""

import argparse
from pathlib import Path

import cv2
import numpy as np


def read_bgra(path: Path) -> tuple[np.ndarray, np.ndarray]:
    image = cv2.imdecode(np.fromfile(path, dtype=np.uint8), cv2.IMREAD_UNCHANGED)
    if image is None:
        raise ValueError(f"Could not read image: {path}")

    if image.ndim == 2:
        bgr = cv2.cvtColor(image, cv2.COLOR_GRAY2BGR)
        alpha = np.full(image.shape, 255, dtype=np.uint8)
    elif image.shape[2] == 3:
        bgr = image
        alpha = np.full(image.shape[:2], 255, dtype=np.uint8)
    elif image.shape[2] == 4:
        bgr = image[:, :, :3]
        alpha = image[:, :, 3]
    else:
        raise ValueError(f"Unsupported image format: {path}")

    return bgr, alpha


def extract_palette(
    palette_bgr: np.ndarray,
    palette_alpha: np.ndarray,
    clusters: int,
    max_samples: int,
    seed: int,
) -> np.ndarray:
    visible_colors = palette_bgr[palette_alpha > 0].reshape(-1, 3)
    if visible_colors.size == 0:
        raise ValueError("The palette image has no visible pixels.")

    rng = np.random.default_rng(seed)
    if len(visible_colors) > max_samples:
        indices = rng.choice(len(visible_colors), max_samples, replace=False)
        visible_colors = visible_colors[indices]

    distinct_colors = np.unique(visible_colors, axis=0)
    if clusters > len(distinct_colors):
        raise ValueError(
            f"Requested {clusters} colors, but the palette has only "
            f"{len(distinct_colors)} distinct sampled colors."
        )

    palette_lab = cv2.cvtColor(
        visible_colors.reshape(-1, 1, 3), cv2.COLOR_BGR2LAB
    ).reshape(-1, 3).astype(np.float32)

    criteria = (
        cv2.TERM_CRITERIA_EPS + cv2.TERM_CRITERIA_MAX_ITER,
        100,
        0.1,
    )
    cv2.setRNGSeed(seed)
    _, _, centers = cv2.kmeans(
        palette_lab,
        clusters,
        None,
        criteria,
        5,
        cv2.KMEANS_PP_CENTERS,
    )

    centers_lab = np.clip(np.rint(centers), 0, 255).astype(np.uint8)
    centers_bgr = cv2.cvtColor(
        centers_lab.reshape(-1, 1, 3), cv2.COLOR_LAB2BGR
    ).reshape(-1, 3)
    return centers_bgr


def recolor(image_bgr: np.ndarray, alpha: np.ndarray, palette_bgr: np.ndarray) -> np.ndarray:
    output = image_bgr.copy()
    visible = alpha.reshape(-1) > 0
    if not np.any(visible):
        return output

    source_lab = cv2.cvtColor(image_bgr, cv2.COLOR_BGR2LAB).reshape(-1, 3)
    palette_lab = cv2.cvtColor(
        palette_bgr.reshape(-1, 1, 3), cv2.COLOR_BGR2LAB
    ).reshape(-1, 3).astype(np.float32)
    source_pixels = source_lab[visible].astype(np.float32)
    mapped = np.empty((len(source_pixels), 3), dtype=np.uint8)

    for start in range(0, len(source_pixels), 8192):
        chunk = source_pixels[start:start + 8192]
        differences = chunk[:, None, :] - palette_lab[None, :, :]
        distances = np.sum(differences * differences, axis=2)
        nearest = np.argmin(distances, axis=1)
        mapped[start:start + len(chunk)] = palette_bgr[nearest]

    output.reshape(-1, 3)[visible] = mapped
    return output


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser(
        description=(
            "Map visible pixels in original/authorized images to a K-means "
            "palette extracted from a reference image."
        )
    )
    parser.add_argument("--palette", required=True, type=Path, help="Reference palette image")
    parser.add_argument("--output-dir", required=True, type=Path, help="Directory for recolored copies")
    parser.add_argument("--clusters", type=int, default=7, help="Number of palette colors (default: 8)")
    parser.add_argument(
        "--max-samples",
        type=int,
        default=100_000,
        help="Maximum visible reference pixels sampled for K-means (default: 100000)",
    )
    parser.add_argument("--seed", type=int, default=0, help="Random seed for reproducible palette extraction")
    parser.add_argument("images", nargs="+", type=Path, help="Input images to recolor")
    args = parser.parse_args()

    if args.clusters < 1:
        parser.error("--clusters must be at least 1")
    if args.max_samples < 1:
        parser.error("--max-samples must be at least 1")
    if not args.palette.is_file():
        parser.error(f"Palette image does not exist: {args.palette}")
    missing = [path for path in args.images if not path.is_file()]
    if missing:
        parser.error("Input image(s) do not exist: " + ", ".join(map(str, missing)))

    return args


def main() -> None:
    args = parse_args()
    palette_bgr, palette_alpha = read_bgra(args.palette)
    palette = extract_palette(
        palette_bgr,
        palette_alpha,
        args.clusters,
        args.max_samples,
        args.seed,
    )

    destinations = [args.output_dir / image.name for image in args.images]
    if len({path.name for path in destinations}) != len(destinations):
        raise ValueError("Input images must have distinct filenames.")
    existing = [path for path in destinations if path.exists()]
    if existing:
        raise FileExistsError(
            "Refusing to overwrite output file(s): " + ", ".join(map(str, existing))
        )

    args.output_dir.mkdir(parents=True, exist_ok=True)
    for source, destination in zip(args.images, destinations):
        image_bgr, alpha = read_bgra(source)
        recolored = recolor(image_bgr, alpha, palette)
        output = np.dstack((recolored, alpha)) if np.any(alpha < 255) else recolored
        extension = destination.suffix or source.suffix
        success, encoded = cv2.imencode(extension, output)
        if not success:
            raise ValueError(f"Could not encode output image: {destination}")
        encoded.tofile(destination)
        print(f"Wrote {destination}")


if __name__ == "__main__":
    main()
