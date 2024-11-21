package ui;

import java.util.ArrayList;

import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import model.BakedGood;
import model.ListofBakedGoods;

import java.awt.Component;
import java.util.ArrayList;
import model.BakedGood;

public class MenuUI extends JInternalFrame {

 public static final int WIDTH = 400;
	public static final int HEIGHT = 300;
	public JTextArea textArea;
	
	/**
	 * Constructor sets up window in which log will be printed on screen
	 * @param parent  the parent component
	 */
	public MenuUI (Component parent) {
		super(" Menu", false, true, false, false);
		textArea = new JTextArea();
		textArea.setEditable(false);
		JScrollPane scrollPane = new JScrollPane(textArea);
		add(scrollPane);
		setSize(WIDTH, HEIGHT);
		setPosition(parent);
		setVisible(true);
	}
	

	
	
	/**
	 * Sets the position of window in which log will be printed relative to 
	 * parent
	 * @param parent  the parent component
	 */
	public void setPosition(Component parent) {
		setLocation(parent.getWidth() - getWidth() - 20,
				parent.getHeight() - getHeight() - 20);
	}


    public void printLog(ArrayList<BakedGood> listofBakedGoods) {
    for (BakedGood b : listofBakedGoods) {
        textArea.setText(textArea.getText() + b.getName() + "\n \n");
    }

    repaint();
}

    
}

