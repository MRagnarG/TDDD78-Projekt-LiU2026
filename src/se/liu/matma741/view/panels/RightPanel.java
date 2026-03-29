package se.liu.matma741.view.panels;

import se.liu.matma741.model.TacticalBoard;

import javax.swing.*;
import java.awt.*;

/**
 * Side panel shown on the right side of the application window.
 * This panel contains controls related to the formations of the
 * teams on the {@link TacticalBoard}, currently the
 * {@link FormationsPanel}.
 */
public class RightPanel extends JPanel
{

    /**
     * Preferred width of the right-side panel in pixels.
     */
    private static final int PANEL_WIDTH = 140;

    /**
     * Creates the right-side control panel.
     *
     * @param board the tactical board used
     */
    public RightPanel(final TacticalBoard board) {
	setLayout(new BorderLayout());
	setBackground(new Color(18, 18, 22));
	setPreferredSize(new Dimension(PANEL_WIDTH, 0));

	add(new FormationsPanel(board), BorderLayout.CENTER);
    }
}
