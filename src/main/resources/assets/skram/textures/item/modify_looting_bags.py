import cv2
import glob
import random

DARK_PIXELS = [
  (5, 5),
  (6, 6),
  (6, 10),
  (6, 11),
  (7, 9),
  (8, 9),
  (9, 9)
]

LIGHTER_PIXELS = [
  (5, 6),
  (6, 7),
  (6, 9),
  (7, 8),
  (8, 8),
  # flower.
  (9, 7),
  (11, 7),
  (10, 6),
  (10, 8)
]

LIGHTEST_PIXELS = [
  (6, 8),
  # flower.
  (10, 7),
]

colors = {
  "looting_bag": {
    "dark": (4, 191, 239, 255),
    "lighter": (19, 204, 251, 255),
    "lightest": (34, 212, 255, 255)
  },
  "giga_bundle": {
    "dark": (85, 0, 72, 255),
    "lighter": (113, 0, 90, 255),
    "lightest": (142, 0, 107, 255)
  },
  "mega_bundle": {
    "dark": (57, 0, 0, 255),
    "lighter": (85, 0, 0, 255),
    "lightest": (113, 0, 0, 255)
  }
}

for bundle_type in colors.keys():
  for f in glob.glob(f"*{bundle_type}.png"):
    im = cv2.imread(f, cv2.IMREAD_UNCHANGED)

    for pixel_list, color_key_name in zip([DARK_PIXELS, LIGHTER_PIXELS, LIGHTEST_PIXELS], ["dark", "lighter", "lightest"]):
      color = colors[bundle_type][color_key_name]
      for pixel in pixel_list:
        im[pixel] = color

    cv2.imwrite(f, im)
