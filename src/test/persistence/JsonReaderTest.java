package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;


import java.io.IOException;
import java.util.ArrayList;


import org.junit.jupiter.api.Test;

import exception.NegativeNumberException;
import model.BakedGood;
import model.ListofBakedGoods;

public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/File.json");
        try {
            ListofBakedGoods bakedGoods = reader.read();
            fail("IOException not thrown!");

        } catch (IOException e) {
            // expected
        } catch (NegativeNumberException e) {
            fail("Negative Exception Not Expected!"); 
        }

    }

    @Test
    void testReaderEmptyFile() {
        JsonReader reader = new JsonReader("data\\testReaderEmptyFile.json");
        try {
            ListofBakedGoods bakedGoods = reader.read();
            assertTrue("New Bakery".equals(bakedGoods.getName()));
            assertEquals(0, bakedGoods.getListOfBakedGoods().size());

        } catch (IOException e) {
            fail("Could't read from file");
        } catch (NegativeNumberException e) {
            fail("Negative Exception Not Expected!"); 
        }
    }


    @Test
    void testReaderGeneralWorkRoom() {
        JsonReader reader = new JsonReader("data\\testReaderGeneralListOfBakedGoods.json");

        try {
            ListofBakedGoods bakedGoods = reader.read();
            assertTrue("My Bakery".equals(bakedGoods.getName()));
            assertEquals(3, bakedGoods.getListOfBakedGoods().size());
            ArrayList<BakedGood> listOfBakedGoods = bakedGoods.getListOfBakedGoods();
            assertEquals(3, listOfBakedGoods.size());
            checkBakedGood("Cinamon Bun", "Wheat Based", 30, 6, 0,
                    20, listOfBakedGoods.get(0));
            checkBakedGood("Lemon Bar", "Vegan", 30, 4, 0,
                    20, listOfBakedGoods.get(1));
            checkBakedGood("Latte Loaf", "Wheat Based", 30, 7, 0,
                    20, listOfBakedGoods.get(2));

        } catch (IOException e) {
            fail("Couldn't read from file");
        } catch (NegativeNumberException e) {
            fail("Negative Exception Not Expected!"); 
        }

    }

}
