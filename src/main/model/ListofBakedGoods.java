package model;

import java.util.ArrayList;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.StringCache;

// Represents a listofBakedGoods sold at a Bakery
public class ListofBakedGoods {

    // REQUIRES : a baked good should only appear once in the list
    private ArrayList<BakedGood> menu;
    private BakedGood bakedGood;

    public ListofBakedGoods() {
        ListofBakedGoods menu = null;
    }

    // EFFECTS ; returns list of bakedgoods in the menu
    public ArrayList getlistofBakedGoods() {
        return new ArrayList<>();
    }

    // EFFECCTS; Adds Baked good to listofBakedGoods
    public void addBakedGood(BakedGood b) {

    }

    // EFFECTS: Removes Baked good from listof Baked good
    public void removeBakedGood(BakedGood b) {
        // ...
    }

    // EFFECTS : produces the name and price of the most bought item.

    public BakedGood getmostBoughtBakedGood() {
        return new BakedGood(null, 0);
    }

     // REQUIRES :d to be either Vegan, Vegetarian, Regualar 
     // EFFECTS : produces list of baked goods with the given specification d 
    public ArrayList getsortedlist(String d){
        return new ArrayList<>(); 
    }

}
