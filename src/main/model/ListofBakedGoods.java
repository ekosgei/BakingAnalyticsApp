package model;

import java.util.ArrayList;
import java.util.List;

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
    public ArrayList<BakedGood> getListofBakedGoods() {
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

     
     // EFFECTS : produces list of Gluten Free baked goods
    public List getListofGlutenFree(){
        return new ArrayList<>(); 
    }

     // EFFECTS : produces list of Vegan baked goods
    public List getListofVegan(){
        return new ArrayList<>(); 
    }

     // EFFECTS : produces list of regular(wheat based) baked goods
     public List getListofRegular(){
        return new ArrayList<>(); 
     }
}
