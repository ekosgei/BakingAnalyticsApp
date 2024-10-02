package model;

//Represents a baked good having a name, dietary classification, prep-time, price(in CAD)

//Daily sales volume, and cost of preparation

public class BakedGood {
    private String name; // baked good name
    private String dietaryClassification; //
    private int prepTime; // should i have an average preptime half an hour unless stated otherwise.
    private int price;
    private int dailySalesVolume; // default 0 until stated otherwise
    private int costOfPreparation;

    /*
     * REQUIRES - name has a non-zero length
     * EFFECTS - constructs a baked good with given name, dietaryClassification and
     * price.
     * preptime is set at 30 minutes, dailysalesVolume at 0, costofPreparation at
     * 20$
     * and dietaryClassification as wheatBased.
     */

    public BakedGood(String name, int price) {
        BakedGood bakedGood = null;

    }


    public String getName() {
        return ""; // stub
    }

    public String getdietaryClassification() {
        return ""; // stub
    }

    public int getPrepTime() {
        return 0; // stub
    }

    public int getPrice() {
        return 0; // stub
    }

    public int getDailySalesVolume() {
        return 0; // stub
    }

    public int getCostOfPreparation() {
        return 0; // stub
    }

    public String setName() {
        return ""; // stub
    }

    public String setDietaryClassification() {
        return ""; // stub
    }

    public int setPrepTime() {
        return 0; // stub
    }

    public int setPrice() {
        return 0; // stub
    }

    public int setDailySalesVolume() {
        return 0; // stub
    }

    public int setCostOfPreparation() {
        return 0; // stub
    }
}
