package com.gildedrose;

class GildedRose {
    public static final int A = 0;  

    private boolean qualityGreaterthanMIN(Item items) {
        return items.quality > 0;
    }

    private boolean qualitySmallerthanMAX(Item items) {
        return items.quality < 50;
    }

    private boolean qualitySmallerthan11(Item items) {
        return items.quality < 11;
    }

    private boolean qualitySmallerthan6(Item items) {
        return items.quality < 6;
    }

    private int add1quality (Item items) {
        return items.quality + 1;
    }

    private int sub1quality (Item items) {
        return items.quality - 1;
    }

    private int sub1sellIn (Item items) {
        return items.sellIn - 1;
    }

    private boolean sellinSmallerthanMIN(Item items) {
        return items.quality > 0;
    }

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public static int max_quality = 50;
    public static int min_quality = 0;

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            if (!items[i].name.equals("Aged Brie") && !items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                if (qualityGreaterthanMIN(items[i])) {
                    if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                        items[i].quality = sub1quality(items[i]);
                    }
                }
            } else {
                if (qualitySmallerthanMAX(item)) {
                    items[i].quality = add1quality(items[i]);

                    if (items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        if (items[i].sellIn < 11) {
                            if (items[i].quality < 50) {
                                items[i].quality = add1quality(items[i]);
                            }
                        }

                        if (items[i].sellIn < 6) {
                            if (qualitySmallerthanMAX(item)) {
                                items[i].quality = add1quality(items[i]);
                            }
                        }
                    }
                }
            }

            if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                items[i].sellIn = sub1quality(items[i]);
            }

            if (sellinSmallerthanMIN(items[i])) {
                if (!items[i].name.equals("Aged Brie")) {
                    if (!items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        if (qualityGreaterthanMIN(item)) {
                            if (!items[i].name.equals("Sulfuras, Hand of Ragnaros") && !items[i].name.equals("Conjured Mana Cake")) {
                                items[i].quality = sub1quality(items[i]);
                            }
                            if (items[i].name.equals("Conjured Mana Cake")){
                                if (items[i].quality <= 0){
                                    items[i].quality = 0;
                                }
                                else {
                                    items[i].quality = items[i].quality - 2;
                                }
                            }
                        }
                    } else {
                        items[i].quality = items[i].quality - items[i].quality;
                    }
                } else {
                    if (qualitySmallerthanMAX(item)) {
                        items[i].quality = Add1quality(items[i]);
                    }
                }
            }
        }
    }
}
