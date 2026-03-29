package se.liu.matma741.view.panels;

import se.liu.matma741.model.TacticalBoard;

import javax.swing.*;
import java.awt.*;

/**
 * Main container panel for the tactical board view.
 * This panel is responsible for placing the {@link FieldPanel}
 * in the center of the application view.
 */
public class MainPanel extends JPanel
{

    /**
     * Creates the main panel for the application.
     *
     * @param board the tactical board used by the field view
     */
    public MainPanel(TacticalBoard board ){
	setLayout(new BorderLayout());
	setBackground(new Color(12,12,14));

	JPanel wrapper = new JPanel(new GridBagLayout());
	wrapper.setBackground(new Color(12, 12, 14));
	wrapper.add(new FieldPanel(board));

	add(wrapper, BorderLayout.CENTER);
    }
}
