package model;

import org.json.JSONObject;

import exception.NegativeNumberException;
import persistence.Writable;

/*
 *  Represents a Baked good having a name, dietary classification, prep-time, 
 *  price(in CAD) Daily sales volume, and cost of preparation
*/

public class BakedGood implements Writable {
    private String name; // name of Baked good
    private String dietaryClassification; // highlights allergens containing such as Gluten
    private int prepTime; // total time taken to prepare
    private double price; // Price of Baked Good
    private int dailySalesVolume; // Amount of the Baked Good sold in a day
    private double costOfPreparation; // total cost of preparation

    /*
     * REQUIRES: name has a non-zero length
     * EFFECTS: constructs a baked good with the given name, and price.
     * preptime is set to 30 minutes, dailysalesVolume to 0, costofPreparation to
     * 20$
     * and dietaryClassification to Wheat Based.
     */

    public BakedGood(String name, Double price) {
        this.name = name;
        this.price = price;
        dietaryClassification = "Wheat Based";
        prepTime = 30;
        dailySalesVolume = 0;
        costOfPreparation = 20;

    }

    public String getName() {
        return this.name;
    }

    public String getdietaryClassification() {
        return this.dietaryClassification;
    }

    public int getPrepTime() {
        return this.prepTime;
    }

    public double getPrice() {
        return this.price;
    }

    public int getDailySalesVolume() {
        return this.dailySalesVolume;
    }

    public double getCostOfPreparation() {
        return this.costOfPreparation;
    }

    // REQUIRES: Name has a non zero length
    public void setName(String s) {
        this.name = s;
    }

    // REQUIRES: Dietary Classification has a non zero length
    public void setDietaryClassification(String c) {
        this.dietaryClassification = c;
    }

    // REQUIRES: Time in minutes
    public void setPrepTime(int t) {
        this.prepTime = t;
    }

    // REQUIRES: Price >= 0
    public void setPrice(Double p) {
        this.price = p;
    }

    // REQUIRES: DailySalesVolume >= 0
    public void setDailySalesVolume(int v) throws NegativeNumberException {
        if (v < 0) {
            throw new NegativeNumberException();
        }
        this.dailySalesVolume = v;
    }

    // REQUIRES: costofpreparation >= 0
    public void setCostOfPreparation(int c) {
        this.costOfPreparation = c;
    }

    // EFFECRS : Changes Baked Good to Json Object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("dietaryClass", dietaryClassification);
        json.put("prepTime", prepTime);
        json.put("price", price);
        json.put("dailySales", dailySalesVolume);
        json.put("costofPrep", costOfPreparation);
        return json;
    }
}
