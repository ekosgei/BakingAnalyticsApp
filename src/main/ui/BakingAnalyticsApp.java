package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;

import exception.NegativeNumberException;
import model.BakedGood;
import model.Event;
import model.EventLog;
import model.ListofBakedGoods;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/*
 * Runs and Displays Baking Analytics application
   
 * /* Found inspiration for this class from the following repositories 
 * https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git
 * https://github.students.cs.ubc.ca/CPSC210/SimpleDrawingPlayer-Starter.git 
 * 
 * 
 */

public class BakingAnalyticsApp extends JFrame {

    private static final String JSON_STORE = "data\\BakingAnalytics.json";
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private JInternalFrame controlPanel;
    private BakedGood bakedGood;
    private ListofBakedGoods menu;
    private ArrayList<BakedGood> bakedGoods;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private JPanel panel;

    /*
     * EFFECTS: Initializes all the Componets of the Jframe,
     * and customizes the look of the window
     */

    public BakingAnalyticsApp() throws FileNotFoundException, NegativeNumberException {

        menu = new ListofBakedGoods("My Bakery");
        panel = new JPanel();

        controlPanel = new JInternalFrame("Control Panel", true, false, false, false);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        customizePanel(panel);
        customizeControlPanel();
        initializeComponents();
        panel.add(controlPanel, BorderLayout.NORTH);

        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                EventLog el = EventLog.getInstance();

                for (Event next : el) {
                    System.out.println(next.toString() + "\n\n");
                }

                System.exit(0);
            }
        });

    }

    /*
     * EFFECTS: Customizes the control panel
     */
    private void customizeControlPanel() {
        controlPanel.setLayout(new FlowLayout());
        controlPanel.pack();
        controlPanel.setVisible(true);
    }

    /*
     * EFFECTS: Customizes the Main panel
     * 
     */
    private void customizePanel(JPanel panel) {
        panel.setBackground(Color.MAGENTA);
        panel.setLayout(new BorderLayout());
        setContentPane(panel);
        setTitle("Baking Analytics");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLocationRelativeTo(null);
        setVisible(true);

    }

    /*
     * EFFECTS: Adds components(panels, buttons) to main Panel
     */
    private void initializeComponents() {

        addButtonPanel();
        addMenu();

    }

    /*
     * EFFECTS: Creates a new Panel with buttons and
     * Adds the new panel to the Control Panel
     */
    private void addButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEADING, 10, 5));
        buttonPanel.setBackground(Color.MAGENTA);
        buttonPanel.add(new JButton(new AddAction()));
        buttonPanel.add(new JButton(new RemoveAction()));
        buttonPanel.add(new JButton(new MenuAction()));
        buttonPanel.add(new JButton(new PopularItemsAction()));
        controlPanel.add(buttonPanel, BorderLayout.CENTER);

    }

    /**
     * EFFECTS: Adds Menus to Menu Bar
     */
    private void addMenu() {
        JMenuBar menuBar = new JMenuBar();
        getDietaryMenu(menuBar);
        getEditMenu(menuBar);
        getSaveMenu(menuBar);
        setJMenuBar(menuBar);
    }

    /*
     * EFFECTS: Sets up Save Menu with Save and Load Option
     */
    private void getSaveMenu(JMenuBar menuBar) {
        JMenu saveMenu = new JMenu("Save/Load");
        saveMenu.setMnemonic('S');
        addMenuItem(saveMenu, new SaveAction(), KeyStroke.getKeyStroke("control S"));
        addMenuItem(saveMenu, new LoadAction(), KeyStroke.getKeyStroke("control L"));
        menuBar.add(saveMenu);
    }

    /*
     * EFFECTS: Sets up Edit menu with edit sales and Dietary class option
     */
    private JMenu getEditMenu(JMenuBar menuBar) {
        JMenu editMenu = new JMenu("Edit");
        editMenu.setMnemonic('E');
        addMenuItem(editMenu, new SetDailySalesAction(), KeyStroke.getKeyStroke("control S"));
        addMenuItem(editMenu, new SetDietaryClassificationAction(), KeyStroke.getKeyStroke("control D"));
        menuBar.add(editMenu);
        return editMenu;
    }
    /*
     * EFFECTS: Sets up Edit menu with options to view vegan, gluten free and Wheat
     * based menus
     */

    private void getDietaryMenu(JMenuBar menuBar) {
        JMenu dietaryMenu = new JMenu("Menu");
        dietaryMenu.setMnemonic('M');

        addMenuItem(dietaryMenu, new VeganAction(),
                KeyStroke.getKeyStroke("control V"));
        menuBar.add(dietaryMenu);

        addMenuItem(dietaryMenu, new GlutenFreeAction(),
                KeyStroke.getKeyStroke("control G"));
        menuBar.add(dietaryMenu);

        addMenuItem(dietaryMenu, new RegularAction(),
                KeyStroke.getKeyStroke("control R"));
        menuBar.add(dietaryMenu);
    }

    /*
     * Represents action to be taken when user wants to load previous data
     * 
     */

    private class LoadAction extends AbstractAction {

        LoadAction() {

            super("Load");

        }
        // EFFECTS:Loads work to file

        @Override
        public void actionPerformed(ActionEvent ex) {
            try {
                menu = jsonReader.read();
                System.out.println("Loaded " + menu.getName() + " from " + JSON_STORE);
            } catch (IOException | NegativeNumberException e) {
                System.out.println("Unable to read from file: " + JSON_STORE);
            }

            successfullMessage();

        }
    }

    /*
     * Represents action to be taken when user wants to save their work
     * 
     */

    private class SaveAction extends AbstractAction {

        SaveAction() {

            super("Save");

        }

        /*
         * MODIFIES : JSON_STORE
         * EFFECTS: Saves work to file
         * 
         */
        @Override
        public void actionPerformed(ActionEvent ex) {

            try {
                jsonWriter.open();
                jsonWriter.write(menu);
                jsonWriter.close();
                System.out.println("Saved " + menu.getName() + " to " + JSON_STORE);
            } catch (FileNotFoundException e) {
                System.out.println("Unable to write to file: " + JSON_STORE);
            }
            successfullMessage();
        }
    }

    /*
     * Represents action to be taken when user wants to add a new Baked Good to Menu
     * 
     */
    private class AddAction extends AbstractAction {

        AddAction() {

            putValue(NAME, "Add Baked Good");
            putValue(SMALL_ICON, new ImageIcon("src\\Bakery Logo.jpg"));
            putValue(SHORT_DESCRIPTION, "Add an item");

        }

        /*
         * EFFECTS: adds given baked good to list of baked goods
         * : outputs an error message if price is a negative number
         * and when the length baked good name is less than 2
         * 
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            String bakedGoodName = getBakedGoodName();
            if (bakedGoodName != null && bakedGoodName.length() > 1) {
                String input = getBakedGoodPrice();

                if (input != null) {

                    try {
                        double bakedGoodPrice = Double.parseDouble(input);
                        if (bakedGoodPrice > 0) {
                            bakedGood = new BakedGood(bakedGoodName, bakedGoodPrice);
                            menu.addBakedGood(bakedGood);
                            successfullMessage();
                            return;
                        }
                    } catch (NumberFormatException ex) {
                        errorMessage();
                        return;
                    }
                }
            }
            errorMessage();
        }

        // EFFECTS : Recieves input from user

        private String getBakedGoodPrice() {
            return JOptionPane.showInputDialog(null,
                    "Enter Price of Baked Good",
                    "Price",
                    JOptionPane.QUESTION_MESSAGE);
        }

        // EFFECTS : Recieves input from user
        private String getBakedGoodName() {
            return JOptionPane.showInputDialog(null,
                    "Enter Name of Baked Good",
                    "Name",
                    JOptionPane.QUESTION_MESSAGE);
        }
    }

    /*
     * Represets action when user wants to remove new Baked Good from Menu
     * 
     */
    private class RemoveAction extends AbstractAction {

        RemoveAction() {
            super("Remove");
        }

        /*
         * EFFECTS: removes given baked good from list of baked goods
         * outputs an error message when given baked good is not in menu
         * 
         */
        @Override
        public void actionPerformed(ActionEvent e) {

            String bakedGoodName = getBakedGoodName();

            if (bakedGoodName != null) {

                BakedGood bakedGoodToBeRemoved = null;
                bakedGoods = menu.getListOfBakedGoods();

                bakedGoodToBeRemoved = findBakedGood(bakedGoodName, bakedGoodToBeRemoved);

                if (bakedGoodToBeRemoved != null) {
                    menu.removeBakedGood(bakedGoodToBeRemoved);
                    successfullMessage();

                } else {
                    notFoundMessage();
                }
            } else {
                errorMessage();
            }

        }

        public BakedGood findBakedGood(String bakedGoodName, BakedGood bakedGoodToBeRemoved) {
            for (BakedGood bakedGood : bakedGoods) {
                if (bakedGood.getName().equals(bakedGoodName)) {
                    bakedGoodToBeRemoved = bakedGood;
                    break;
                }
            }
            return bakedGoodToBeRemoved;
        }

        private String getBakedGoodName() {
            return JOptionPane.showInputDialog(null,
                    "Enter Name of Baked Good you Wish to Remove",
                    "Name",
                    JOptionPane.QUESTION_MESSAGE);
        }
    }

    /*
     * Represents the action taken when user wants to view entire Menu
     * 
     */
    private class MenuAction extends AbstractAction {

        MenuAction() {

            super("View Menu");

        }

        /*
         * EFFECTS; displays menu of entire menu to screen
         * 
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            MenuUI m;
            m = new MenuUI(BakingAnalyticsApp.this);
            panel.add((MenuUI) m);
            ArrayList<BakedGood> listOfBakedGoods = menu.getListOfBakedGoods();
            m.printLog(listOfBakedGoods);
        }
    }

    /*
     * Represents action to be taken when user wants to view the popular Item
     */

    private class PopularItemsAction extends AbstractAction {

        PopularItemsAction() {
            super("Popular Items");

        }

        /*
         * 
         * EFFECTS; produces most bought items bought in a day
         * 
         */
        @Override
        public void actionPerformed(ActionEvent e) {

            ArrayList<BakedGood> mostBought = menu.getMostBoughtBakedGood();
            for (BakedGood bakedGood : mostBought) {
                JOptionPane.showMessageDialog(null, "Name: " + bakedGood.getName() + ", Price: "
                        + bakedGood.getPrice() + " Sales: " + bakedGood.getDailySalesVolume(), "Information",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        }

    }

    /*
     * Represents action to be taken when user wants to view the vegan options in
     * the menu
     */
    private class VeganAction extends AbstractAction {
        VeganAction() {

            super("Vegan Options");
        }

        // EFFECTS: display's menu of vegan options to screen

        @Override
        public void actionPerformed(ActionEvent e) {
            MenuUI v;
            v = new MenuUI(BakingAnalyticsApp.this);
            panel.add((MenuUI) v);
            ArrayList<BakedGood> veganOptions = menu.getListOfVegan();
            v.printLog(veganOptions);
        }

    }

    /*
     * Represents action to be taken when user wants to view Gluten free options in
     * the menu
     */
    private class GlutenFreeAction extends AbstractAction {

        GlutenFreeAction() {

            super("GlutenFree Options");
        }

        // EFFECTS: display's menu of Gluten Free options to screen
        @Override
        public void actionPerformed(ActionEvent e) {
            MenuUI g;
            g = new MenuUI(BakingAnalyticsApp.this);
            panel.add((MenuUI) g);
            ArrayList<BakedGood> glutenFreeOptions = menu.getListOfGlutenFree();
            g.printLog(glutenFreeOptions);

        }

    }

    /*
     * Represents action to be taken when user wants to view Wheat Based options in
     * the menu
     */

    private class RegularAction extends AbstractAction {

        RegularAction() {
            super("Wheat-Based Options");
        }

        // EFFECTS: display's menu of wheat Based options to screen

        @Override
        public void actionPerformed(ActionEvent e) {
            MenuUI w;
            w = new MenuUI(BakingAnalyticsApp.this);
            panel.add((MenuUI) w);
            ArrayList<BakedGood> wheatBakedGoods = menu.getListOfRegular();
            w.printLog(wheatBakedGoods);

        }
    }

    /*
     * Represents action to be taken when user wants to set Daily Saled Volume of a
     * particular Baked Good.
     */

    private class SetDailySalesAction extends AbstractAction {

        SetDailySalesAction() {
            super("Daily Sales");
        }

        /*
         * EFFECTS: Finds names of baked goos in the list of bake goods and sets the
         * daily sales Volume.
         * if the name is not found an error message is outputted
         * 
         */

        @Override
        public void actionPerformed(ActionEvent e) {

            String bakedGoodName = getBakedGoodName();

            if (bakedGoodName != null) {
                BakedGood bakedGoodToSetDailySales = null;
                bakedGoods = menu.getListOfBakedGoods();

                bakedGoodToSetDailySales = findBakedGood(bakedGoodName, bakedGoodToSetDailySales);

                if (bakedGoodToSetDailySales != null) {

                    String input = getInput(bakedGoodName);

                    if (input != null) {
                        setDailySales(bakedGoodToSetDailySales, input);

                    }

                }
            } else {
                errorMessage();
            }
        }

        private void setDailySales(BakedGood bakedGoodToSetDailySales, String input) {
            int dailySalesVolume = Integer.parseInt(input);

            try {
                bakedGoodToSetDailySales.setDailySalesVolume(dailySalesVolume);
                successfullMessage();
                return;

            } catch (NegativeNumberException ex) {
                errorMessage();
                return;
            }
        }

        private String getInput(String bakedGoodName) {
            return JOptionPane.showInputDialog(null,
                    "Enter the Number of Sales of " + bakedGoodName + " today:",
                    "Daily Sales",
                    JOptionPane.QUESTION_MESSAGE);
        }

        private BakedGood findBakedGood(String bakedGoodName, BakedGood bakedGoodToSetDailySales) {
            for (BakedGood bakedGood : bakedGoods) {
                if (bakedGood.getName().equals(bakedGoodName)) {
                    bakedGoodToSetDailySales = bakedGood;
                }
            }
            return bakedGoodToSetDailySales;
        }

        private String getBakedGoodName() {
            return JOptionPane.showInputDialog(null,
                    "Enter Name of Baked Good you Wish to Set the Daily Sales Volume",
                    "Name",
                    JOptionPane.QUESTION_MESSAGE);
        }

    }

    /*
     * Represents action to be taken when user wants to set the Dietary
     * Classification of a particular Baked Good.
     * (either Wheat Based, Vegan or GlutenFree)
     */
    private class SetDietaryClassificationAction extends AbstractAction {

        SetDietaryClassificationAction() {
            super("Dietary Class");
        }

        // EFFECTS: Sets Baked Good Dietary Class to one ofWheat Based, Vegan or
        // GlutenFree)
        // if the name is not found an error message is outputted
        @Override
        public void actionPerformed(ActionEvent e) {
            String bakedGoodName = getBakedGoodName();

            if (bakedGoodName != null) {
                BakedGood bakedGoodtoModify = null;
                bakedGoods = menu.getListOfBakedGoods();
                bakedGoodtoModify = findBakedGood(bakedGoodName, bakedGoodtoModify);

                if (bakedGoodtoModify != null) {
                    setClassification(bakedGoodtoModify);
                    return;
                }

            } else {
                errorMessage();
            }
        }

        private void setClassification(BakedGood bakedGoodtoModify) {
            String classification = getClassification();
            bakedGoodtoModify.setDietaryClassification(classification);
            successfullMessage();
        }

        private BakedGood findBakedGood(String bakedGoodName, BakedGood bakedGoodtoModify) {
            for (BakedGood bakedGood : bakedGoods) {
                if (bakedGood.getName().equals(bakedGoodName)) {
                    bakedGoodtoModify = bakedGood;
                }
            }
            return bakedGoodtoModify;
        }

        private String getClassification() {
            return JOptionPane.showInputDialog(null,
                    "Please enter one of Wheat Based, Vegan or Gluten Free::",
                    "Dietary Class",
                    JOptionPane.QUESTION_MESSAGE);
        }

        private String getBakedGoodName() {
            return JOptionPane.showInputDialog(null,
                    "Please enter name of baked good you wish to modify",
                    "Name",
                    JOptionPane.QUESTION_MESSAGE);
        }

    }

    /**
     * Adds an item with given handler to the given menu
     * 
     * @param theMenu     menu to which new item is added
     * @param action      handler for new menu item
     * @param accelerator keystroke accelerator for this menu item
     */
    private void addMenuItem(JMenu theMenu, AbstractAction action, KeyStroke accelerator) {
        JMenuItem menuItem = new JMenuItem(action);
        menuItem.setMnemonic(menuItem.getText().charAt(0));
        menuItem.setAccelerator(accelerator);
        theMenu.add(menuItem);
    }

    // EFFECTS: Prints Error Message to Screen

    private void errorMessage() {

        JOptionPane.showMessageDialog(null, "Invalid input. Please try again",
                "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    // EFFECTS: Prints Sucess Message to Screen
    private void successfullMessage() {

        JOptionPane.showMessageDialog(null, " Action Successful", "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    // EFFECTS: Prints Baked Good Not Found Message to Screen

    private void notFoundMessage() {
        JOptionPane.showMessageDialog(null, " BakedGood with the Name Provided Not Found",
                "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    // EFFECTS: runs the application
    public static void main(String[] args) throws Exception {

        try {
            for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
            new BakingAnalyticsApp();

        } catch (Exception e) {
            System.out.println("Unable to run application: file not found");
        }

    }
}
