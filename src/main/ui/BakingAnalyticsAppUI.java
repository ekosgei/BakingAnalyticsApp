package ui;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.border.Border;

import exception.NegativeNumberException;
import model.BakedGood;
import model.ListofBakedGoods;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/*
 * Runs and Displays App
 */
public class BakingAnalyticsAppUI extends JFrame {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private JComboBox<String> printCombo;
    private JDesktopPane desktop;
    private JInternalFrame controlPanel;
    private BakingAnalyticsApp App;
    private BakedGood bakedGood;
    private ListofBakedGoods menu;
    private ArrayList<BakedGood> bakedGoods;

    /**
     * Constructor sets up button panel, key pad and visual alarm status window.
     * 
     * @throws NegativeNumberException
     * @throws FileNotFoundException
     */
    public BakingAnalyticsAppUI() throws FileNotFoundException, NegativeNumberException {
        menu = new ListofBakedGoods("My Bakery");
        // ac.addAlarmObserver(new AlarmSiren());

        desktop = new JDesktopPane();

        // desktop.addMouseListener(new DesktopFocusAction());
        controlPanel = new JInternalFrame("Control Panel", true, false, false, false);
        controlPanel.setLayout(new BorderLayout());

        setContentPane(desktop);
        setTitle("Baking Analytics");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLocationRelativeTo(null);
        setVisible(true);
        initializeComponents();

        controlPanel.pack();
        controlPanel.setVisible(true);
        desktop.add(controlPanel, BorderLayout.WEST);

    }

    /*
     * EFFECTS: Adds components(panels, buttons) to window
     */
    private void initializeComponents() {

        addButtonPanel();
        addMenu();

    }

    /*
     * Helper to add control buttons
     */
    private void addButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEADING, 10, 5));
        buttonPanel.setBackground(Color.MAGENTA);
        buttonPanel.setLayout(new GridLayout(0, 2));
        buttonPanel.add(new JButton(new AddAction()));
        buttonPanel.add(new JButton(new RemoveAction()));
        buttonPanel.add(new JButton(new MenuAction()));
        buttonPanel.add(new JButton(new PopularItemsAction()));

        controlPanel.add(buttonPanel, BorderLayout.CENTER);

    }

    /**
     * Adds menu bar.
     */
    private void addMenu() {
        JMenuBar menuBar = new JMenuBar();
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

        JMenu editMenu = new JMenu("Edit");
        editMenu.setMnemonic('E');
        addMenuItem(editMenu, new SetDailySalesAction(), KeyStroke.getKeyStroke("control S"));
        addMenuItem(editMenu, new SetDietaryClassificationAction(), KeyStroke.getKeyStroke("control D"));
        menuBar.add(editMenu);

        setJMenuBar(menuBar);
    }

    /*
     * Represents action to be taken when user wants to add a new Baked Good to Menu
     * 
     */
    private class AddAction extends AbstractAction {

        AddAction() {

            super("Add Baked Good");

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String bakedGoodName = JOptionPane.showInputDialog(null,
                    "Enter Name of Baked Good",
                    "Name",
                    JOptionPane.QUESTION_MESSAGE);

            if (bakedGoodName != null && bakedGoodName.length() > 1) {
                String input = JOptionPane.showInputDialog(null,
                        "Enter Price of Baked Good",
                        "Price",
                        JOptionPane.QUESTION_MESSAGE);

                if (input != null) {

                    try {
                        double bakedGoodPrice = Double.parseDouble(input);

                        if (bakedGoodPrice > 0) {

                            bakedGood = new BakedGood(bakedGoodName, bakedGoodPrice);
                            menu.addBakedGood(bakedGood);

                            JOptionPane.showMessageDialog(null, bakedGoodName + " Price: " + bakedGoodPrice +
                                    " successfully added!", "Information", JOptionPane.INFORMATION_MESSAGE);

                        } else {
                            errorMessage();
                        }

                    } catch (NumberFormatException ex) {
                        errorMessage();

                    }
                }
            } else {
                errorMessage();
            }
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

        @Override
        public void actionPerformed(ActionEvent e) {

            String bakedGoodName = JOptionPane.showInputDialog(null,
                    "Enter Name of Baked Good you Wish to Remove",
                    "Name",
                    JOptionPane.QUESTION_MESSAGE);

            if (bakedGoodName != null) {

                BakedGood bakedGoodToBeRemoved = null;
                bakedGoods = menu.getListOfBakedGoods();

                for (BakedGood bakedGood : bakedGoods) {
                    if (bakedGood.getName().equals(bakedGoodName)) {
                        bakedGoodToBeRemoved = bakedGood;
                        break;
                    }
                }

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
    }

    /*
     * Represents the action taken when user wants to view entire Menu
     * 
     */
    private class MenuAction extends AbstractAction {

        MenuAction() {

            super("View Menu");

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            MenuUI m;
            m = new MenuUI(BakingAnalyticsAppUI.this);
            desktop.add((MenuUI) m);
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

        @Override
        public void actionPerformed(ActionEvent e) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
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

        @Override
        public void actionPerformed(ActionEvent e) {
            MenuUI v;
            v = new MenuUI(BakingAnalyticsAppUI.this);
            desktop.add((MenuUI) v);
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

        @Override
        public void actionPerformed(ActionEvent e) {
            MenuUI g;
            g = new MenuUI(BakingAnalyticsAppUI.this);
            desktop.add((MenuUI) g);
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

        @Override
        public void actionPerformed(ActionEvent e) {
            MenuUI w;
            w = new MenuUI(BakingAnalyticsAppUI.this);
            desktop.add((MenuUI) w);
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

        @Override
        public void actionPerformed(ActionEvent e) {

            String bakedGoodName = JOptionPane.showInputDialog(null,
                    "Enter Name of Baked Good you Wish to Set the Daily Sales Volume",
                    "Name",
                    JOptionPane.QUESTION_MESSAGE);

            if (bakedGoodName != null) {
                BakedGood bakedGoodToSetDailySales = null;
                bakedGoods = menu.getListOfBakedGoods();

                for (BakedGood bakedGood : bakedGoods) {
                    if (bakedGood.getName().equals(bakedGoodName)) {
                        bakedGoodToSetDailySales = bakedGood;
                    }
                }

                if (bakedGoodToSetDailySales != null) {

                    String input = JOptionPane.showInputDialog(null,
                            "Enter the Number of Sales of " + bakedGoodName + " today:",
                            "Daily Sales",
                            JOptionPane.QUESTION_MESSAGE);

                    if (input != null) {
                        int dailySalesVolume = Integer.parseInt(input);

                        try {
                            bakedGoodToSetDailySales.setDailySalesVolume(dailySalesVolume);
                            successfullMessage();
                            return;

                        } catch (NegativeNumberException ex) {
                            errorMessage();
                            return;
                        }

                    } else {
                        errorMessage();
                    }
                } else {
                    notFoundMessage();
                }
            } else {
                errorMessage();
            }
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

        @Override
        public void actionPerformed(ActionEvent e) {
            String bakedGoodName = JOptionPane.showInputDialog(null,
                    "Please enter name of baked good you wish to modify",
                    "Name",
                    JOptionPane.QUESTION_MESSAGE);

            if (bakedGoodName != null) {
                BakedGood bakedGoodtoModify = null;
                bakedGoods = menu.getListOfBakedGoods();

                for (BakedGood bakedGood : bakedGoods) {
                    if (bakedGood.getName().equals(bakedGoodName)) {
                        bakedGoodtoModify = bakedGood;
                    }

                    if (bakedGoodtoModify != null) {

                        String classification = JOptionPane.showInputDialog(null,
                                "Please enter one of Wheat Based, Vegan or Gluten Free::",
                                "Dietary Class",
                                JOptionPane.QUESTION_MESSAGE);

                        bakedGoodtoModify.setDietaryClassification(classification);
                        successfullMessage();

                    }
                    notFoundMessage();
                }
            }
            errorMessage();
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

    private void errorMessage() {

        JOptionPane.showMessageDialog(null, "Invalid input. Please try again",
                "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    private void successfullMessage() {

        JOptionPane.showMessageDialog(null, " Action Succefull", "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    private void notFoundMessage() {
        JOptionPane.showMessageDialog(null, " BakedGood with the Name Provided Not Found",
                "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) throws Exception {

        try {
            new BakingAnalyticsAppUI();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application: file not found");
        }
    }
}
