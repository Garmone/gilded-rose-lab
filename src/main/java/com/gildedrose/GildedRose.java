package com.gildedrose;

class GildedRose {
    Item[] items;

    public static final String BackStage = "Backstage passes to a TAFKAL80ETC concert";
    public static final String Sulfuras = "Sulfuras, Hand of Ragnaros";
    public static final String Brie = "Aged Brie";
    public static final String Conjured = "Conjured Mana Cake";
    public static final int MAX_QUALITY = 50;
    public static final int MIN_QUALITY = 0;
    public static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    public static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    private boolean QualityGreaterThanMIN_QUALITY(Item item) {
        return item.quality > MIN_QUALITY;
    }

    private boolean isBelowMAX_QUALITY(Item item) {
        return item.quality < MAX_QUALITY;
    }

    private boolean SellIn_Backstage_Double_Increase(Item item) {
        return item.sellIn <= BACKSTAGE_DOUBLE_INCREASE_DAYS;
    }

    private boolean SellIn_Backstage_Triple_Increase(Item item) {
        return item.sellIn <= BACKSTAGE_TRIPLE_INCREASE_DAYS;
    }

    private boolean hasPassedSellByDate(Item item) {
        return item.sellIn < 0;
    }

    private int AddOneQuality(Item item) {
        return item.quality + 1;
    }

    private int SubtractOneQuality(Item item) {
        return item.quality - 1;
    }

    private int SubtractOneSellin(Item item) {
        return item.sellIn - 1;
    }

    private int degradeTwiceAsFast(Item item) {
        int quality = item.quality - 2;
        if (quality < MIN_QUALITY) {
        return MIN_QUALITY;
        }
        return quality;
    } 

    private boolean isBrie(Item item) {
        return item.name.equals(Brie);
    }

    private boolean isBackStage(Item item) {
        return item.name.equals(BackStage);
    }

    private boolean isLegendary(Item item) {
        return item.name.equals(Sulfuras);
    }

    private boolean isConjured(Item item) {
        return item.name.equals(Conjured);
    }

    public void updateQuality() {
        for (Item item : items) {
            if (isConjured(item)) {
                item.sellIn = SubtractOneSellin(item);
                item.quality = degradeTwiceAsFast(item);
                if (hasPassedSellByDate(item)) {
                    item.quality = degradeTwiceAsFast(item);
                }
            } else {
                if (!isBrie(item) && !isBackStage(item)) {
                    if (QualityGreaterThanMIN_QUALITY(item) && !isLegendary(item)) {
                        item.quality = SubtractOneQuality(item);
                    }
                } else if (isBelowMAX_QUALITY(item)) {
                    item.quality = AddOneQuality(item);

                    if (isBackStage(item)) {
                        if (SellIn_Backstage_Double_Increase(item) && isBelowMAX_QUALITY(item)) {
                            item.quality = AddOneQuality(item);
                        }
                        if (SellIn_Backstage_Triple_Increase(item) && isBelowMAX_QUALITY(item)) {
                            item.quality = AddOneQuality(item);
                        }
                    }
                }

                if (!isLegendary(item)) {
                    item.sellIn = SubtractOneSellin(item);
                }

                if (hasPassedSellByDate(item)) {
                    if (isBrie(item)) {
                        if (isBelowMAX_QUALITY(item)) {
                            item.quality = AddOneQuality(item);
                        }
                    } else if (isBackStage(item)) {
                        item.quality = MIN_QUALITY;
                    } else if (QualityGreaterThanMIN_QUALITY(item) && !isLegendary(item)) {
                        item.quality = SubtractOneQuality(item);
                    }
                }
            }
        }
    }
}