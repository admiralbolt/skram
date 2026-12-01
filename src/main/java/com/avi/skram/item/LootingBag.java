package com.avi.skram.item;

public class LootingBag extends BundleItem {
  public static final String NAME = "looting_bag";
  public static final int MAX_CAPACITY = 512;

  public LootingBag(Properties properties) {
    super(properties, MAX_CAPACITY);
  }
}
