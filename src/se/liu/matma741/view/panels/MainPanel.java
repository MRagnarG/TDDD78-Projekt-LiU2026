package se.liu.matma741.view.panels;

import se.liu.matma741.model.TacticalBoard;

import javax.swing.*;
import java.awt.*;

public class MainPanel extends JPanel
{

    public MainPanel(TacticalBoard board ){
	setLayout(new BorderLayout());
	setBackground(new Color(12,12,14));

	JPanel wrapper = new JPanel(new GridBagLayout());
	wrapper.setBackground(new Color(12, 12, 14));
	wrapper.add(new FieldPanel(board));

	add(wrapper, BorderLayout.CENTER);
    }
}
