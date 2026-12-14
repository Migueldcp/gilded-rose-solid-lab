package com.gildedrose;

import static com.gildedrose.GildedRoseTest.afterOneDay;
import static com.gildedrose.GildedRoseTest.assertItem;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

//@Disabled("Delete this line when you start adding Fresh Fish")
class FreshFishTest {

    private static final String FRESH_FISH = "Fresh Fish";

    @Test
    void losesThreeQualityPointsBeforeTheSellByDate() {
        Item item = afterOneDay(FRESH_FISH, 5, 20);

        assertItem(item, 4, 17);
    }

    @Test
    void losesThreeQualityPointsOnTheLastDayToSell() {
        Item item = afterOneDay(FRESH_FISH, 1, 20);

        assertItem(item, 0, 17);
    }

    @Test
    void isWorthlessOnceTheSellByDateHasPassed() {
        Item item = afterOneDay(FRESH_FISH, 0, 20);

        assertItem(item, -1, 0);
    }

    @Test
    void neverHasNegativeQuality() {
        Item item = afterOneDay(FRESH_FISH, 5, 2);

        assertItem(item, 4, 0);
    }
}
