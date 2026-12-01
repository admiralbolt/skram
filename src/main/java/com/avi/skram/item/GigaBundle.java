package com.avi.skram.item;

public class GigaBundle extends BundleItem {
  public static final String NAME = "giga_bundle";
  public static final int MAX_CAPACITY = 256;

  public GigaBundle(Properties properties) {
    super(properties, MAX_CAPACITY);
  }
}
