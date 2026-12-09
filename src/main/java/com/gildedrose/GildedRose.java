package com.gildedrose;

class GildedRose {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured Mana Cake";
    private static final int MAX_QUALITY = 50;
    private static final int MIN_QUALITY = 0;
    private static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    private static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            endOfDay(item);
        }
    }

    private void endOfDay(Item item) {
        if (isLegendary(item)) {
            return;
        }
        updateItemQuality(item);
        item.sellIn = item.sellIn - 1;
        if (hasPassedSellByDate(item)) {
            updateQualityAfterSellByDate(item);
        }
    }

    private void updateItemQuality(Item item) {
        if (isConjured(item)) {
            degradeTwiceAsFast(item);
        } else if (!isAgedBrie(item) && !isBackstagePass(item)) {
            if (hasQualityAboveMinimum(item)) {
                decreaseQualityByOne(item);
            }
        } else if (isBelowMaxQuality(item)) {
            increaseQualityByOne(item);

            if (isBackstagePass(item)) {
                int daysToConcert = item.sellIn;
                if (daysToConcert <= BACKSTAGE_DOUBLE_INCREASE_DAYS && isBelowMaxQuality(item)) {
                    increaseQualityByOne(item);
                }
                if (daysToConcert <= BACKSTAGE_TRIPLE_INCREASE_DAYS && isBelowMaxQuality(item)) {
                    increaseQualityByOne(item);
                }
            }
        }
    }

    private void updateQualityAfterSellByDate(Item item) {
        if (isAgedBrie(item)) {
            if (isBelowMaxQuality(item)) {
                increaseQualityByOne(item);
            }
        } else if (isBackstagePass(item)) {
            item.quality = MIN_QUALITY;
        } else if (isConjured(item)) {
            degradeTwiceAsFast(item);
        } else if (hasQualityAboveMinimum(item)) {
            decreaseQualityByOne(item);
        }
    }

    private void increaseQualityByOne(Item item) {
        item.quality = item.quality + 1;
    }

    private void decreaseQualityByOne(Item item) {
        item.quality = item.quality - 1;
    }

    private void degradeTwiceAsFast(Item item) {
        item.quality = item.quality - 2;
        if (item.quality < MIN_QUALITY) {
            item.quality = MIN_QUALITY;
        }
    }

    private boolean hasQualityAboveMinimum(Item item) {
        return item.quality > MIN_QUALITY;
    }

    private boolean isBelowMaxQuality(Item item) {
        return item.quality < MAX_QUALITY;
    }

    private boolean hasPassedSellByDate(Item item) {
        return item.sellIn < 0;
    }

    private boolean isAgedBrie(Item item) {
        return item.name.equals(AGED_BRIE);
    }

    private boolean isBackstagePass(Item item) {
        return item.name.equals(BACKSTAGE_PASS);
    }

    private boolean isLegendary(Item item) {
        return item.name.equals(SULFURAS);
    }

    private boolean isConjured(Item item) {
        return item.name.equals(CONJURED);
    }
}