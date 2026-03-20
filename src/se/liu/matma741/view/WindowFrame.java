package se.liu.matma741.view;

import se.liu.matma741.view.panels.MainPanel;

import javax.swing.*;
import java.awt.*;

public class WindowFrame extends JFrame
{
    public WindowFrame() {
	setTitle("DrawingBoard");
	setSize(1280, 720);
	setLocationRelativeTo(null);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setResizable(false);


	MainPanel main = new MainPanel();
	this.add(main, BorderLayout.CENTER);

	setVisible(true);
    }

    public static void main(String[] args){
	SwingUtilities.invokeLater(()-> new WindowFrame());
    }
}
