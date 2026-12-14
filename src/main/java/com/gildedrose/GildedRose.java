package com.gildedrose;

class GildedRose {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured";

    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;
    private static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    private static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;

    abstract class ShelfItem {
        protected final Item item;
        ShelfItem(Item item) { this.item = item; }
        void endOfDay() {
            updateQuality();
            item.sellIn = item.sellIn - 1;
        }
        protected abstract void updateQuality();
        protected void increaseQuality(int amount){
            item.quality = Math.min(MAX_QUALITY, item.quality + amount);
        }
        protected void decreaseQuality(int amount){
            item.quality = Math.max(MIN_QUALITY, item.quality - amount);
        }
        protected boolean hasPassedSellByDate(){
            return item.sellIn <= 0;
        }
    }    

    class AgedBrie extends ShelfItem {
        AgedBrie(Item item) { super(item); }
        protected void updateQuality() { increaseQuality(hasPassedSellByDate() ? 2 : 1); }
    } 

    class BackstagePass extends ShelfItem {
        BackstagePass(Item item) { super(item); }
        protected void updateQuality() { updateBackstagePass(item); }
    }
    
    class ConjuredItem extends ShelfItem {
        ConjuredItem(Item item) { super(item); }
        protected void updateQuality() { decreaseQuality(hasPassedSellByDate() ? 4 : 2); }
    } 
    
    class NormalItem extends ShelfItem {
        NormalItem(Item item) { super(item); }
        protected void updateQuality() { decreaseQuality(hasPassedSellByDate() ? 2 : 1); }
    } 
    
    class LegendaryItem extends ShelfItem {
        LegendaryItem(Item item) { super(item); }
        void endOfDay() {

        } 
        protected void updateQuality() {  }
    } 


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
    }

    private void updateItemQuality(Item item) {
        if (item.name.equals(AGED_BRIE)) {
            increaseQuality(item, hasPassedSellByDate(item) ? 2 : 1);
        } else if (item.name.equals(BACKSTAGE_PASS)) {
            updateBackstagePass(item);
        } else if (item.name.startsWith(CONJURED)) {
            decreaseQuality(item, hasPassedSellByDate(item) ? 4 : 2);
        } else {
            decreaseQuality(item, hasPassedSellByDate(item) ? 2 : 1);
        }
    }

    private void updateBackstagePass(Item item) {
        if (hasPassedSellByDate(item)) {
            item.quality = MIN_QUALITY;
            return;
        }
        increaseQuality(item, backstagePassIncrease(item.sellIn));
    }

    private int backstagePassIncrease(int daysToConcert) {
        if (daysToConcert <= BACKSTAGE_TRIPLE_INCREASE_DAYS) {
            return 3;
        }
        if (daysToConcert <= BACKSTAGE_DOUBLE_INCREASE_DAYS) {
            return 2;
        }
        return 1;
    }

    private boolean isLegendary(Item item) {
        return item.name.equals(SULFURAS);
    }

    private boolean hasPassedSellByDate(Item item) {
        return item.sellIn <= 0;
    }

    private void increaseQuality(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    private void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }
}
