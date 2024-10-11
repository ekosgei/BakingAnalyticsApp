package model;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.StringCache;

// Represents a listofBakedGoods sold at a Bakery

public class ListofBakedGoods {

    private ArrayList<BakedGood> listofBakedGoods;
  
    /* REQUIRES: 
     * EFFECTS:  Constructs an empty arraylist(no baked goods in the list)
     * 
     */
    public ListofBakedGoods() {
        listofBakedGoods = new ArrayList<>();
    }

    // EFFECTS ; returns list of bakedgoods in the menu
    public ArrayList<BakedGood> getListofBakedGoods() {
        return new ArrayList<>();
    }

    /* REQUIRES: a baked good should not be already in the list 
     * 
     * EFFECCTS; Adds Baked good to listofBakedGoods
     */     
    public void addBakedGood(BakedGood b) {

    }

    // EFFECTS: Removes Baked good from listofBaked good
    public void removeBakedGood(BakedGood b) {
        // ...
    }

    /* 
     *  REQUIRES; listofBakedGoodsLength > 0
     *  EFFECTS : produces a list of Baked goods with 
     *  the most number of sales
     * 
     * 
     */
    

    public ArrayList<BakedGood> getMostBoughtBakedGood() {
        return new ArrayList<>();
    }

    /* EFFECTS : produces list of Gluten Free baked goods, 
    * Empty arrayList if there are no gluten free options
    
    */ 
   

    public ArrayList<BakedGood> getListOfGlutenFree(){
        return new ArrayList<>(); 
    }

     // EFFECTS : produces list of Vegan baked goods
    public ArrayList<BakedGood> getListOfVegan(){
        return new ArrayList<>(); 
    }

     // EFFECTS : produces list of regular(wheat based) baked goods
     public ArrayList<BakedGood> getListOfRegular(){
        return new ArrayList<>(); 
     }

}
