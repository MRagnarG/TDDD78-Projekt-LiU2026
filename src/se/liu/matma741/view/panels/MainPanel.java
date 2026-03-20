package se.liu.matma741.view.panels;

import javax.swing.*;
import java.awt.*;

public class MainPanel extends JPanel
{
    public MainPanel() {
	setLayout(new BorderLayout());
	setBackground(new Color(12,12,14));

	JPanel wrapper = new JPanel(new GridBagLayout());
	wrapper.setBackground(new Color(12, 12, 14));
	wrapper.add(new FieldPanel());

	add(wrapper, BorderLayout.CENTER);

    }
}
