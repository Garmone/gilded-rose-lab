package com.gildedrose;

class GildedRose {
    Item[] items;

    public static final String BackStage = "Backstage passes to a TAFKAL80ETC concert";
    public static final String Sulfuras = "Sulfuras, Hand of Ragnaros";
    public static final String Brie = "Aged Brie";
    public static final String Conjured = "Conjured";
    public static final int MaxQuality = 50;
    public static final int MinQuality = 0;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    private boolean QualityGreaterThanMinQuality(Item item) {
        return item.quality > MinQuality;
    }

    private boolean QualityLessThanMaxQuality(Item item) {
        return item.quality < MaxQuality;
    }

    private boolean SellInLessThanEleven(Item item) {
        return item.sellIn < 11;
    }

    private boolean SellInLessThanSix(Item item) {
        return item.sellIn < 6;
    }

    private boolean isExpired(Item item) {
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

    private void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(MinQuality, item.quality - amount);
    }

    private boolean isBrie(Item item) {
        return item.name.equals(Brie);
    }

    private boolean isBackStage(Item item) {
        return item.name.equals(BackStage);
    }

    private boolean isSulfuras(Item item) {
        return item.name.equals(Sulfuras);
    }

    private boolean isConjured(Item item) {
        return item.name.startsWith(Conjured);
    }

    private void updateConjured(Item item) {
        item.sellIn = SubtractOneSellin(item);
        decreaseQuality(item, isExpired(item) ? 4 : 2);
    }

    public void updateQuality() {
        for (Item item : items) {
            if (isConjured(item)) {
                updateConjured(item);
                continue;
            }

            if (!isBrie(item) && !isBackStage(item)) {
                if (QualityGreaterThanMinQuality(item) && !isSulfuras(item)) {
                    item.quality = SubtractOneQuality(item);
                }
            } else if (QualityLessThanMaxQuality(item)) {
                item.quality = AddOneQuality(item);

                if (isBackStage(item)) {
                    if (SellInLessThanEleven(item) && QualityLessThanMaxQuality(item)) {
                        item.quality = AddOneQuality(item);
                    }
                    if (SellInLessThanSix(item) && QualityLessThanMaxQuality(item)) {
                        item.quality = AddOneQuality(item);
                    }
                }
            }

            if (!isSulfuras(item)) {
                item.sellIn = SubtractOneSellin(item);
            }

            if (isExpired(item)) {
                if (isBrie(item)) {
                    if (QualityLessThanMaxQuality(item)) {
                        item.quality = AddOneQuality(item);
                    }
                } else if (isBackStage(item)) {
                    item.quality = MinQuality;
                } else if (QualityGreaterThanMinQuality(item) && !isSulfuras(item)) {
                    item.quality = SubtractOneQuality(item);
                }
            }
        }
    }
}