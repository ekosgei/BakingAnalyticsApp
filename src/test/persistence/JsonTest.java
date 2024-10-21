package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import model.BakedGood;

public class JsonTest {
    protected void checkBakedGood(String name, String dietaryClass,
            int prepTime, int price, int dailySales, int costofPrep, BakedGood b) {

        assertEquals(name, b.getName());
        assertEquals(dietaryClass, b.getdietaryClassification());
        assertEquals(prepTime, b.getPrepTime());
        assertEquals(price, b.getPrice());
        assertEquals(dailySales, b.getDailySalesVolume());
        assertEquals(costofPrep, b.getCostOfPreparation());

    }

}
