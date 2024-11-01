package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exception.NegativeNumberException;

public class ListofBakedGoodsTest {
    private ListofBakedGoods listofBakedGoods;
    private BakedGood cinamonBun;
    private BakedGood lemonbar;
    private BakedGood latteLoaf;
    private BakedGood haystack;
    private BakedGood glutenFreePie;
    private BakedGood veganPie;
    ArrayList<BakedGood> bakedGoods;
    ArrayList<BakedGood> glutenFree;
    ArrayList<BakedGood> vegan;
    ArrayList<BakedGood> mostBought;
    ArrayList<BakedGood> regular;

    @BeforeEach
    void runBefore() {
        listofBakedGoods = new ListofBakedGoods("My Bakery");
        cinamonBun = new BakedGood("Cinamon Bun", 6.00);
        lemonbar = new BakedGood("Lemon Bar", 4.00);
        latteLoaf = new BakedGood("Latte Loaf", 7.00);
        haystack = new BakedGood("Haystack", 2.00);
        glutenFreePie = new BakedGood("Gluten Free Pie", 10.00);
        veganPie = new BakedGood("Vegan Pie", 10.00);
        bakedGoods = listofBakedGoods.getListOfBakedGoods();
        haystack.setDietaryClassification("Gluten Free");
        lemonbar.setDietaryClassification("Vegan");
        veganPie.setDietaryClassification("Vegan");
        glutenFreePie.setDietaryClassification("Gluten Free");

    }
    // test constructor

    @Test
    void listofBakedGoodsConstructorTestTest() {
        assertEquals(0, bakedGoods.size());

    }

    @Test
    void getMostBoughtBakedGoodSingleBakedGoodTest() {
        try {
            cinamonBun.setDailySalesVolume(10);
            listofBakedGoods.addBakedGood(cinamonBun);

         mostBought = listofBakedGoods.getMostBoughtBakedGood();

        assertEquals(1, mostBought.size());
        assertTrue(mostBought.contains(cinamonBun));

        assertEquals(1, bakedGoods.size());
        } catch (NegativeNumberException e) {
          fail("Negative Exception Not Expected!!");
        }
        

    }

    @Test
    void getMostBoughtBakedGoodWithDifferentSalesCountTest() {
        try {
            cinamonBun.setDailySalesVolume(10);
            lemonbar.setDailySalesVolume(15);

            listofBakedGoods.addBakedGood(cinamonBun);
            listofBakedGoods.addBakedGood(lemonbar);
    
            mostBought = listofBakedGoods.getMostBoughtBakedGood();
    
            assertEquals(1, mostBought.size());
            assertTrue(bakedGoods.contains(lemonbar));
    
            assertEquals(2, bakedGoods.size());
    
        } catch (NegativeNumberException e) {
            fail("Negative Exception Not Expected!!");
        }
       
    }

    @Test
    void getMostBoughtBakedGoodWithSameCountTest() {
        try {
            latteLoaf.setDailySalesVolume(4);
            lemonbar.setDailySalesVolume(4);
        haystack.setDailySalesVolume(3);

        listofBakedGoods.addBakedGood(latteLoaf);
        listofBakedGoods.addBakedGood(lemonbar);
        listofBakedGoods.addBakedGood(haystack);

        mostBought = listofBakedGoods.getMostBoughtBakedGood();

        assertEquals(2, mostBought.size());
        assertTrue(mostBought.contains(latteLoaf));
        assertTrue(mostBought.contains(lemonbar));

        assertEquals(3, bakedGoods.size());
        } catch (NegativeNumberException e) {
            fail("Negative Exception Not Expected!!"); 
        }
        
    }

    @Test
    void getListofGlutenFreeWhenSingleGlutenFreeItemExistsTest() {

        listofBakedGoods.addBakedGood(haystack);

        glutenFree = listofBakedGoods.getListOfGlutenFree();

        assertEquals(1, glutenFree.size());
        assertTrue(glutenFree.contains(haystack));

        assertEquals(1, bakedGoods.size());

    }

    @Test
    void getListofGlutenFreeWhenMultipleGlutenFreeItemsExistsTest() {

        listofBakedGoods.addBakedGood(cinamonBun);
        listofBakedGoods.addBakedGood(haystack);
        listofBakedGoods.addBakedGood(lemonbar);
        listofBakedGoods.addBakedGood(glutenFreePie);

        glutenFree = listofBakedGoods.getListOfGlutenFree();

        assertEquals(2, glutenFree.size());
        assertTrue(glutenFree.contains(haystack));
        assertTrue(glutenFree.contains(glutenFreePie));

        assertEquals(4, bakedGoods.size());

    }

    @Test
    void getListofGlutenFreeNoGlutenFreeOptionExistsTest() {

        listofBakedGoods.addBakedGood(cinamonBun);
        listofBakedGoods.addBakedGood(lemonbar);

        glutenFree = listofBakedGoods.getListOfGlutenFree();

        assertEquals(0, glutenFree.size());

        assertEquals(2, bakedGoods.size());
    }

    @Test
    void getListOfVeganWhenSingleVeganOptionExists() {

        listofBakedGoods.addBakedGood(lemonbar);

        vegan = listofBakedGoods.getListOfVegan();

        assertEquals(1, vegan.size());
        assertTrue(vegan.contains(lemonbar));

        assertEquals(1, bakedGoods.size());

    }

    @Test
    void getListOfVeganWhenMultipleVeganOptionExists() {

        listofBakedGoods.addBakedGood(cinamonBun);
        listofBakedGoods.addBakedGood(haystack);
        listofBakedGoods.addBakedGood(lemonbar);
        listofBakedGoods.addBakedGood(veganPie);

        vegan = listofBakedGoods.getListOfVegan();

        assertEquals(2, vegan.size());
        assertTrue(vegan.contains(lemonbar));
        assertTrue(vegan.contains(veganPie));

        assertEquals(4, bakedGoods.size());

    }

    @Test
    void getListofVeganWhenNoVeganOptionExistsTest() {

        listofBakedGoods.addBakedGood(cinamonBun);
        listofBakedGoods.addBakedGood(haystack);

        vegan = listofBakedGoods.getListOfVegan();

        assertEquals(0, vegan.size());

        assertEquals(2, bakedGoods.size());

    }

    @Test
    void getListOfRegularWhenSingleRegularOptionExistsTest() {

        listofBakedGoods.addBakedGood(cinamonBun);

        regular = listofBakedGoods.getListOfRegular();

        assertEquals(1, regular.size());
        assertTrue(regular.contains(cinamonBun));

        assertEquals(1, bakedGoods.size());

    }

    @Test
    void getListOfRegularWhenMultipleRegularOptionsExistsTest() {

        listofBakedGoods.addBakedGood(cinamonBun);
        listofBakedGoods.addBakedGood(haystack);
        listofBakedGoods.addBakedGood(lemonbar);
        listofBakedGoods.addBakedGood(latteLoaf);

        regular = listofBakedGoods.getListOfRegular();

        assertEquals(2, regular.size());
        assertTrue(regular.contains(cinamonBun));
        assertTrue(regular.contains(latteLoaf));

        assertEquals(4, bakedGoods.size());

    }

    @Test
    void getListOfRegularNoOptionExistsTest() {
        regular = listofBakedGoods.getListOfRegular();

        listofBakedGoods.addBakedGood(lemonbar);
        listofBakedGoods.addBakedGood(haystack);

        assertEquals(0, regular.size());

        assertEquals(2, bakedGoods.size());

    }

    @Test
    void addBakedGoodTestBakedGoodAlreadyThere() {
        listofBakedGoods.addBakedGood(lemonbar);
        listofBakedGoods.addBakedGood(haystack);
        listofBakedGoods.addBakedGood(lemonbar);

        assertEquals(2, bakedGoods.size());
        assertTrue(bakedGoods.contains(lemonbar));
        assertTrue(bakedGoods.contains(haystack));
    }

    @Test
    void removeBakedGoodTest() {

        listofBakedGoods.addBakedGood(lemonbar);
        listofBakedGoods.addBakedGood(haystack);
        assertEquals(2, bakedGoods.size());

        listofBakedGoods.removeBakedGood(lemonbar);

        assertEquals(1, bakedGoods.size());
        assertTrue(bakedGoods.contains(haystack));

    }

    @Test
    void removeBakedGoodWhenBakedGoodIsNotInList() {

        listofBakedGoods.addBakedGood(lemonbar);
        listofBakedGoods.addBakedGood(haystack);
        assertEquals(2, bakedGoods.size());

        listofBakedGoods.removeBakedGood(cinamonBun);

        assertEquals(2, bakedGoods.size());
        assertTrue(bakedGoods.contains(haystack));
        assertTrue(bakedGoods.contains(lemonbar));

    }

}
