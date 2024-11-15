package ui;

import java.io.FileNotFoundException;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;

import exception.NegativeNumberException;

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

    /**
     * Constructor sets up button panel, key pad and visual alarm status window.
     * 
     * @throws NegativeNumberException
     * @throws FileNotFoundException
     */
    public BakingAnalyticsAppUI() throws FileNotFoundException, NegativeNumberException {
        // App = new BakingAnalyticsApp();
        // ac.addAlarmObserver(new AlarmSiren());

        desktop = new JDesktopPane();

        // desktop.addMouseListener(new DesktopFocusAction());
        controlPanel = new JInternalFrame("Control Panel", false, false, false, false);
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


    }


    /*
     * Helper to add control buttons
     */
    private void addButtonPanel() {
        JPanel buttonPanel = new JPanel();
     //   buttonPanel.setLayout(new FlowLayout(FlowLayout.LEADING, 10, 5));
        buttonPanel.setBackground(Color.MAGENTA);
        buttonPanel.setLayout(new GridLayout(0,2));
        buttonPanel.add(new JButton(new AddAction()));
        buttonPanel.add(new JButton(new RemoveAction()));
        buttonPanel.add(new JButton(new MenuAction()));
        buttonPanel.add(new JButton(new PopularItemsAction()));
        buttonPanel.add(new JButton(new VeganAction()));
        buttonPanel.add(new JButton(new GlutenFreeAction()));


        controlPanel.add(buttonPanel, BorderLayout.CENTER);

    }

/*
 * Represents action to be taken when user wants to add a new Baked Good to Menu
 * 
 */
    private class AddAction extends AbstractAction {

        AddAction() {

            super("Add");

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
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
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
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
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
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
     * Represents action to be taken when user wants to view the vegan options in the menu
     */
    private class VeganAction extends AbstractAction {
        VeganAction() {

            super("Vegan Options");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
        }

    }
/*
 * Represents action to be taken when user wants to view Gluten free options in the menu
 */
    private class GlutenFreeAction extends AbstractAction {

        GlutenFreeAction() {

            super("GlutenFree Options");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
        }

    }

    public static void main(String[] args) throws Exception {

        try {
            new BakingAnalyticsAppUI();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application: file not found");
        }
    }
}
