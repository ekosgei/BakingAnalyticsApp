package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// represents a bakingAnalytics having a collection of listofBakedGoods
public class BakingAnalytics implements Writable {

    private String name;
    private List<ListofBakedGoods> bakedGoods;

    //Effects: constructs workroom with a name and emptylist of Baked Goods
    public BakingAnalytics(String name){

    }

    public String getName(){
        return""; //stub
    }

    // MODIFIES: this 
    // EFFECTS: adds List of Baked Goods to this Baking Analytics 
    public void addListOfBakedGood(){
        // stub
    }

    //EFFECTS: returns an unmordiies list of List of BakedGoods
    public List<ListofBakedGoods> getListOfBakedGoods(){
      return new ArrayList<>(); // stub  
    }

    //EFFECTS: returns number of List of Baked Goods in this Baking Analytics
public int numListOfBakedGoods(){
    return 0; //stub
}


    @Override
    public JSONObject toJson() {
    return new JSONObject();    
    }

    //EEFECTS returns Listof Baked of Goods in this Baking Analytics as a Json array. 
    private JSONArray bakedGoodsToJson(){
       return new JSONArray(); // stub
    }

}
