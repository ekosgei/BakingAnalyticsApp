package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import exception.NegativeNumberException;
import model.BakedGood;
import model.ListofBakedGoods;
import persistence.JsonReader;
import persistence.JsonWriter;

// Baking Analytics application
// Constructor sets up button panel, key pad and visual Baking Analytics Window.

/* Found inspiration for this class from the following repositories 
 * https://github.students.cs.ubc.ca/CPSC210/TellerApp and the FlashCard ReviewerApp from 
 * Lab 4.2
 * 
 */
public class BakingAnalyticsApp {

    private static final String JSON_STORE = "data\\BakingAnalytics.json";
    private ListofBakedGoods menu;
    private ArrayList<BakedGood> glutenFreeOptions;
    private ArrayList<BakedGood> regularOptions;
    private ArrayList<BakedGood> veganOptions;
    private ArrayList<BakedGood> bakedGoods;
    private BakedGood bakedGood;
    private ArrayList<BakedGood> mostBought;
    private Scanner input;
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    // EFFECTS: runs the application

    public BakingAnalyticsApp() throws FileNotFoundException, NegativeNumberException {
        boolean keepGoing = true;
        String command = null;

        init();
        System.out.println("Welcome to the BakingAnalytics app!");

        while (keepGoing) {
            displayMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                System.out.println("Do you wish to save your work?(yes / no)");
                String name = this.input.next();

                if (name.equals("yes")) {
                    saveWork();
                }

                keepGoing = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("\nGoodbye!");
    }

    // MODIFIES: this
    // EFFECTS: processes user's command

    private void processCommand(String command) throws NegativeNumberException {
        if (command.equals("a")) {
            doAddBakedGood();
        } else if (command.equals("r")) {
            doRemoveBakedGood();
        } else if (command.equals("p")) {
            doMostBoughtGood();
        } else if (command.equals("m")) {
            doMenu();
        } else if (command.equals("v")) {
            doVeganOptions();
        } else if (command.equals("g")) {
            doGlutenFreeOptions();
        } else if (command.equals("w")) {
            doRegularOptions();
        } else if (command.equals("d")) {
            modifyDietaryClassification();
        } else if (command.equals("s")) {
            setDailySalesVolume();
        } else if (command.equals("sv")) {
            saveWork();
        } else if (command.equals("l")) {
            loadWork();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    private void saveWork() {
        try {
            jsonWriter.open();
            jsonWriter.write(menu);
            jsonWriter.close();
            System.out.println("Saved " + menu.getName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    private void loadWork() throws NegativeNumberException {
        try {
            menu = jsonReader.read();
            System.out.println("Loaded " + menu.getName() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: initializes accounts
    private void init() {
        menu = new ListofBakedGoods("My Bakery");
        glutenFreeOptions = new ArrayList<>();
        veganOptions = new ArrayList<>();
        regularOptions = new ArrayList<>();
        mostBought = new ArrayList<>();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\ta -> add");
        System.out.println("\tr -> remove");
        System.out.println("\tm -> menu");
        System.out.println("\tp -> popular items");
        System.out.println("\tg -> gluten free options");
        System.out.println("\tv -> vegan options");
        System.out.println("\tw -> wheat Based options");
        System.out.println("\td -> set dietary classification");
        System.out.println("\ts -> set daily sales volume");
        System.out.println("\tq -> quit");
        System.out.println("\tsv -> save work room to file");
        System.out.println("\tl -> load work room from file");
    }

    /*
     * REQUIRES: baked goos name should be more that one string long,
     * and price > 0
     * MODIFIES ; listofBakedGoods
     * EFFECTS: adds baked Goods into list of Baked Goods
     * 
     */
    private void doAddBakedGood() {
        System.out.println("Please enter name of baked good:");
        String name = this.input.next();
        if (name.length() <= 1) {
            System.out.println("Name should more than I charachter Long");
        }

        System.out.println("\nPlease enter the price of baked good:");
        double price = this.input.nextDouble();

        if (price < 0) {
            System.out.println("Price cannot be a negative number");
        } else {
            bakedGood = new BakedGood(name, price);
            menu.addBakedGood(bakedGood);

            System.out.println("\n Bakedgood name: " + name + ", Price: " + price + " successfully added!");
        }
    }

    /*
     * EFFECTS: removes given baked good from list of baked goods
     * 
     */
    private void doRemoveBakedGood() {
        System.out.println("Please enter name of baked good you wish to remove");
        String name = this.input.next();

        BakedGood bakedGoodToBeRemoved = null;
        bakedGoods = menu.getListOfBakedGoods();

        for (BakedGood bakedGood : bakedGoods) {
            if (bakedGood.getName().equals(name)) {
                bakedGoodToBeRemoved = bakedGood;
                break;
            }
        }

        if (bakedGoodToBeRemoved != null) {
            menu.removeBakedGood(bakedGoodToBeRemoved);
            System.out.println("\n Baked good " + name + " has been successfully removed");
        } else {
            System.out.println("\n BakedGood with the name" + name + " not fount");
        }
    }

    /*
     * EFFECTS; produces most bought items bought in a day
     * 
     */
    private void doMostBoughtGood() {
        mostBought = menu.getMostBoughtBakedGood();
        for (BakedGood bakedGood : mostBought) {
            System.out.println("Name: " + bakedGood.getName() + ", Price: " + bakedGood.getPrice());

        }
    }

    // EFFECTS: prints lists of bakedGoods(name and price)

    private void doMenu() {
        bakedGoods = menu.getListOfBakedGoods();
        for (BakedGood bakedGood : bakedGoods) {
            System.out.println("Name: " + bakedGood.getName() + ", Price: " + bakedGood.getPrice());
        }

    }

    // EFFECTS: prints lists of vegan options
    private void doVeganOptions() {
        veganOptions = menu.getListOfVegan();

        for (BakedGood bakedGood : veganOptions) {
            System.out.println("Name: " + bakedGood.getName() + ", Price: " + bakedGood.getPrice());

        }

    }

    // EFFECTS: prints lists of glutenFree options
    private void doGlutenFreeOptions() {
        glutenFreeOptions = menu.getListOfGlutenFree();

        for (BakedGood bakedGood : glutenFreeOptions) {
            System.out.println("Name: " + bakedGood.getName() + ", Price: " + bakedGood.getPrice());
        }

    }

    private void doRegularOptions() {
        regularOptions = menu.getListOfRegular();

        for (BakedGood bakedGood : regularOptions) {
            System.out.println("Name: " + bakedGood.getName() + ", Price:" + bakedGood.getPrice());
        }

    }

    // EFFECTS: Finds name of baked good in the list and modifies the baked goods
    // Dietary Classification
    // if the name is not found an error message is outputted
    private void modifyDietaryClassification() {
        System.out.println("Please enter name of baked good you wish to modify");
        String name = this.input.next();

        BakedGood bakedGoodtoModify = null;
        bakedGoods = menu.getListOfBakedGoods();

        for (BakedGood bakedGood : bakedGoods) {
            if (bakedGood.getName().equals(name)) {
                bakedGoodtoModify = bakedGood;
                System.out.println("\nPlease enter one of Wheat Based, Vegan or Gluten Free:");
                String classification = this.input.next();
                bakedGoodtoModify.setDietaryClassification(classification);
                System.out.println("\n Dietary Classification " + bakedGoodtoModify.getName() + " was modified to "
                        + classification);
                return;
            }
        }
        System.out.println("\n No baked Good with the name " + name + " found");
    }

    /*
     * EFFECTS: Finds names of baked goos in the list of bake goods and sets the
     * daily sales Volume.
     * if the name is not found an error message is outputted
     * 
     */
    private void setDailySalesVolume() {

        System.out.println("Please enter name of baked good for which you wish to set the daily sales volume");
        String name = this.input.next();

        BakedGood bakedGoodToSetDailySales = null;
        bakedGoods = menu.getListOfBakedGoods();

        for (BakedGood bakedGood : bakedGoods) {
            if (bakedGood.getName().equals(name)) {
                bakedGoodToSetDailySales = bakedGood;

                System.out.println("\nPlease enter the Number of Sales of " + name + " today:");
                int dailySalesVolume = this.input.nextInt();

                try {
                    bakedGoodToSetDailySales.setDailySalesVolume(dailySalesVolume);
                    System.out.println("\n Daily Sales Volume for " + name + " has been set to " + dailySalesVolume);
                    return;
                } catch (NegativeNumberException e) {
                    System.out.println("Daily Sales cannot be less than 0");
                    return;
                }

            }
        }
        System.out.println("\n No baked Good with the name " + name + " found");
    }

}