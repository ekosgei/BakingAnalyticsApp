package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;

public class BakedGoodTest {
    private BakedGood cinamonBun;
    private BakedGood lemonBar;
    // private BakedGood latteLoaf;
    // private BakedGood haystack;

    @BeforeEach
    void runBefore() {
        cinamonBun = new BakedGood("Cinamon Bun", 6);
        lemonBar = new BakedGood("Lemon Bar", 4);
        // BakedGood latteLoaf = new BakedGood("Latte Loaf", 7);
        // BakedGood haystack = new BakedGood("Haystack", 2);

    }

    // test constructor
    @Test
    void BakedGoodTest() {
        assertEquals("Cinamon Bun", cinamonBun.getName());
        assertEquals(6, cinamonBun.getPrice());
        assertEquals(30, cinamonBun.getPrepTime());
        assertEquals(0, cinamonBun.getDailySalesVolume());
        assertEquals(20, cinamonBun.getCostOfPreparation());
        assertEquals("WheatBased", cinamonBun.getdietaryClassification());

    }

    @Test
    void setNameTest() {
        cinamonBun.setName("Cinamon Cake");
        assertEquals("Cinamon Cake", cinamonBun.getName());
    }

    @Test
    void setPriceTest() {
        cinamonBun.setPrice(10);
        assertEquals(10, cinamonBun.getPrice());
    }

    @Test
    void setPrepTimeTest() {
        cinamonBun.setPrepTime(60);
        assertEquals(60, cinamonBun.getPrepTime());
    }

    @Test
    void setDailySalesVolumeTest() {

        cinamonBun.setDailySalesVolume(20);
        assertEquals(20, cinamonBun.getPrepTime());
    }

    @Test
    void setCostOfPreparationTest() {

        cinamonBun.setCostOfPreparation(15);
        assertEquals(15, cinamonBun.getCostOfPreparation());
    }

    @Test
    void setDietaryClassificationTest() {
        lemonBar.setDietaryClassification("Vegan");
        assertEquals("Vegan", lemonBar.getdietaryClassification());
    }
}
