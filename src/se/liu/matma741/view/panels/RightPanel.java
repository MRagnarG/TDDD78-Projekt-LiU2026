package se.liu.matma741.view.panels;

import se.liu.matma741.model.TacticalBoard;

import javax.swing.*;
import java.awt.*;

public class RightPanel extends JPanel
{

    private static final int PANEL_WIDTH = 140;

    public RightPanel(final TacticalBoard board) {
	setLayout(new BorderLayout());
	setBackground(new Color(18, 18, 22));
	setPreferredSize(new Dimension(PANEL_WIDTH, 0));

	add(new FormationsPanel(board), BorderLayout.CENTER);
    }
}
