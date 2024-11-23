package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exception.NegativeNumberException;
import model.BakedGood;
import model.ListofBakedGoods;

public class JsonWriterTest extends JsonTest {

    private BakedGood cinamonBun;
    private BakedGood lemonbar;
    private BakedGood latteLoaf;
    private ListofBakedGoods bakedGoods;
    private ListofBakedGoods emptyList;

    @BeforeEach
    void runBefore() {

        bakedGoods = new ListofBakedGoods("My Bakery");
        emptyList = new ListofBakedGoods("New Bakery");
        cinamonBun = new BakedGood("Cinamon Bun", 6.00);
        lemonbar = new BakedGood("Lemon Bar", 4.00);
        latteLoaf = new BakedGood("Latte Loaf", 7.00);
        bakedGoods.addBakedGood(cinamonBun);
        bakedGoods.addBakedGood(lemonbar);
        bakedGoods.addBakedGood(latteLoaf);
        lemonbar.setDietaryClassification("Vegan");
    }

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");

        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyWorkroom() {
        try {
            JsonWriter writer = new JsonWriter("data\\testWriterEmptyListOfBakedGoods.json");
            writer.open();
            writer.write(emptyList);
            writer.close();

            JsonReader reader = new JsonReader("data\\testWriterEmptyListOfBakedGoods.json");
            bakedGoods = reader.read();
            assertTrue("New Bakery".equals(bakedGoods.getName()));
            assertEquals(0, emptyList.getListOfBakedGoods().size());

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        } catch (NegativeNumberException e) {
            fail("Negative Exception Not Expected!!"); 
        }
    }

    @Test
    void testWriterGeneralWorkroom() {
        try {
            JsonWriter writer = new JsonWriter("data\\testWriterGeneralListOfBakedGoods.json");
            writer.open();
            writer.write(bakedGoods);
            writer.close();

            JsonReader reader = new JsonReader("data\\testWriterGeneralListOfBakedGoods.json");
            bakedGoods = reader.read();
            assertTrue("My Bakery".equals(bakedGoods.getName()));
            ArrayList<BakedGood> listOfBakedGoods = bakedGoods.getListOfBakedGoods();
            assertEquals(3, listOfBakedGoods.size());
            checkBakedGood("Cinamon Bun", "Wheat Based", 30, 6, 0,
                    20, listOfBakedGoods.get(0));
            checkBakedGood("Lemon Bar", "Vegan", 30, 4, 0,
                    20, listOfBakedGoods.get(1));
            checkBakedGood("Latte Loaf", "Wheat Based", 30, 7, 0,
                    20, listOfBakedGoods.get(2));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        } catch (NegativeNumberException e) {
            fail("Negative Exception Not Expected!!"); 
        }
    }
}
