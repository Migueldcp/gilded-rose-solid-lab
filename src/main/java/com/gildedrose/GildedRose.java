package com.gildedrose;

class GildedRose {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured";
    private static final String FRESH_FISH = "Fresh Fish";

    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;
    private static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    private static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;

    class ShelfItems {
        static ShelfItem of(Item item) { // static: called on the class, ShelfItems.of(item)
            if (item.name.equals(AGED_BRIE)) return new AgedBrie(item);
            if (item.name.equals(BACKSTAGE_PASS)) return new BackstagePass(item);
            if (item.name.equals(SULFURAS)) return new LegendaryItem(item);
            if (item.name.startsWith(CONJURED)) return new ConjuredItem(item);
            if (item.name.startsWith(FRESH_FISH)) return new FreshFish(item);
            return new NormalItem(item);
        }
    }

    static abstract class ShelfItem {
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

    static class AgedBrie extends ShelfItem {
        AgedBrie(Item item) { super(item); }
        protected void updateQuality() { increaseQuality(hasPassedSellByDate() ? 2 : 1); }
    } 

    static class BackstagePass extends ShelfItem {
        BackstagePass(Item item) { super(item); }
        protected void updateQuality() { 
            if (hasPassedSellByDate()) {
                item.quality = MIN_QUALITY;
                return;
            }
            increaseQuality(backstagePassIncrease(item.sellIn));
        }

        int backstagePassIncrease(int daysToConcert) {
            if (daysToConcert <= BACKSTAGE_TRIPLE_INCREASE_DAYS) {
                return 3;
            }
            if (daysToConcert <= BACKSTAGE_DOUBLE_INCREASE_DAYS) {
                return 2;
            }
            return 1;
        } 
    }
    
    static class ConjuredItem extends ShelfItem {
        ConjuredItem(Item item) { super(item); }
        protected void updateQuality() { decreaseQuality(hasPassedSellByDate() ? 4 : 2); }
    } 
    
    static class NormalItem extends ShelfItem {
        NormalItem(Item item) { super(item); }
        protected void updateQuality() { decreaseQuality(hasPassedSellByDate() ? 2 : 1); }
    } 
    
    static class LegendaryItem extends ShelfItem {
        LegendaryItem(Item item) { super(item); }
        void endOfDay() {

        } 
        protected void updateQuality() {  }
    } 
    
    static class FreshFish extends ShelfItem {
        FreshFish(Item item) { super(item); }
        protected void updateQuality() { decreaseQuality(hasPassedSellByDate() ? 999 : 3); }
    } 

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            ShelfItems.of(item).endOfDay();
        }
    }
}
