package com.avi.skram.item;

public class MegaBundle extends BundleItem {
  public static final String NAME = "mega_bundle";
  public static final int MAX_CAPACITY = 128;

  public MegaBundle(Properties properties) {
    super(properties, MAX_CAPACITY);
  }
}
