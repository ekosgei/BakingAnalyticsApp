package model;

import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exception.NegativeNumberException;

public class BakedGoodTest {
    private BakedGood cinamonBun;

    @BeforeEach
    void runBefore() {
        cinamonBun = new BakedGood("Cinamon Bun", 6.00);
    }

    // test constructor
    @Test
    void bakedGoodConstructorTest() {
        assertEquals("Cinamon Bun", cinamonBun.getName());
        assertEquals(6, cinamonBun.getPrice());
        assertEquals(30, cinamonBun.getPrepTime());
        assertEquals(0, cinamonBun.getDailySalesVolume());
        assertEquals(20, cinamonBun.getCostOfPreparation());
        assertEquals("Wheat Based", cinamonBun.getdietaryClassification());

    }

    @Test
    void setNameTest() {
        cinamonBun.setName("Cinamon Cake");
        assertEquals("Cinamon Cake", cinamonBun.getName());
    }

    @Test
    void setPriceTest() {
        cinamonBun.setPrice(10.00);
        assertEquals(10, cinamonBun.getPrice());
    }

    @Test
    void testSetDailySalesVolume() {
        try {
            cinamonBun.setDailySalesVolume(5);
        } catch (NegativeNumberException e) {
            fail("Integer was positive!");
        }
        assertEquals(5, cinamonBun.getDailySalesVolume());
    }

    @Test
    void testSetDailySalesVolumeNegativeNum() {
        try {
            cinamonBun.setDailySalesVolume(-2);
            fail("Exception not thrown!");
        } catch (NegativeNumberException e) {
            // expected

        }
        assertEquals(0, cinamonBun.getDailySalesVolume());

    }

}
