package model;

import java.util.ArrayList;

// Represents a listofBakedGoods sold at a Bakery

public class ListofBakedGoods {

    private ArrayList<BakedGood> listOfBakedGoods;
    private ArrayList<BakedGood> vegan;

    /*
     * REQUIRES:
     * EFFECTS: Constructs an empty arraylist(no baked goods in the list)
     * 
     */
    public ListofBakedGoods() {
        listOfBakedGoods = new ArrayList<>();
    }

    // EFFECTS ; returns list of bakedgoods in the menu
    public ArrayList<BakedGood> getListOfBakedGoods() {
        return listOfBakedGoods;
    }

    /*
     * REQUIRES: a baked good should not be already in the list
     * 
     * EFFECCTS; Adds Baked good to listofBakedGoods
     */
    public void addBakedGood(BakedGood b) {

        if (false == listOfBakedGoods.contains(b)) {
            listOfBakedGoods.add(b);
        }

    }

    // EFFECTS: Removes Baked good from listofBaked good
    public void removeBakedGood(BakedGood b) {
        listOfBakedGoods.remove(b);
    }

    /*
     * REQUIRES; listofBakedGoodsLength > 0
     * EFFECTS : produces a list of Baked goods with
     * the most number of sales
     * 
     * 
     */

    public ArrayList<BakedGood> getMostBoughtBakedGood() {
        ArrayList<BakedGood> mostBought = new ArrayList<>();

        int maximumSales = 0;

        // first element > second element - keep first element
        for (BakedGood bakedGood : listOfBakedGoods) {
            int sales = bakedGood.getDailySalesVolume();
            if (sales > maximumSales) {
                maximumSales = sales;
                mostBought.clear();
                mostBought.add(bakedGood);

            } else if (sales == maximumSales) {
                mostBought.add(bakedGood);

            }
        }
        return mostBought;
    }

    // first elemet = second element - keep both
    // have an accumulator list

    /*
     * EFFECTS : produces list of Gluten Free baked goods,
     * Empty arrayList if there are no gluten free options
     * 
     */

    public ArrayList<BakedGood> getListOfGlutenFree() {
        /// if dietary restriction is = "GlutenFree" add to list
        ArrayList<BakedGood> glutenFree = new ArrayList<BakedGood>();

        for (BakedGood bakedGood : listOfBakedGoods) {

            String classification = bakedGood.getdietaryClassification();
            if (classification.equals("Gluten Free")) {
                glutenFree.add(bakedGood);

            }
        }
        return glutenFree;
    }

    // EFFECTS : produces list of Vegan baked goods
    public ArrayList<BakedGood> getListOfVegan() {

        vegan = new ArrayList<BakedGood>();

        for (BakedGood bakedGood : listOfBakedGoods) {

            if ("Vegan".equals(bakedGood.getdietaryClassification())) {

                vegan.add(bakedGood);
            }
        }
        return vegan;
    }

    // EFFECTS : produces list of regular(wheat based) baked goods
    public ArrayList<BakedGood> getListOfRegular() {

        ArrayList<BakedGood> regular = new ArrayList<BakedGood>();

        for (BakedGood bakedGood : listOfBakedGoods) {

            if ((bakedGood.getdietaryClassification()).equals("Wheat Based")) {
                regular.add(bakedGood);

            }
        }
        return regular;
    }

}
