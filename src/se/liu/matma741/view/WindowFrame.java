package se.liu.matma741.view;

import se.liu.matma741.model.TacticalBoard;
import se.liu.matma741.model.Team;
import se.liu.matma741.view.panels.MainPanel;
import se.liu.matma741.view.panels.RightPanel;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window for DrawingBoard.
 *
 * <p>Creates and lays out the main application window containing
 * the {@link se.liu.matma741.view.panels.FieldPanel} and
 * the {@link se.liu.matma741.view.panels.FormationsPanel}.</p>
 */
public class WindowFrame extends JFrame
{
    private static final int WINDOW_WIDTH = 1280;
    private static final int WINDOW_HEIGHT = 720;

    /**
     * Creates and displays the main application window.
     *
     * @param board the tactical board shown in this window
     */
    public WindowFrame(TacticalBoard board) {
	setTitle("DrawingBoard");
	setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
	setLocationRelativeTo(null);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setResizable(false);

	this.add(new MainPanel(board),  BorderLayout.CENTER);
	this.add(new RightPanel(board), BorderLayout.EAST);

	setVisible(true);
    }

    /**
     * Starts the tactical board application.
     * The UI is created on the Swing event dispatch thread. A test
     * {@link TacticalBoard} with two sample teams is created and then
     * shown inside a new WindowFrame.
     *
     */
    public static void main(String[] args) {
	SwingUtilities.invokeLater(() -> {
	    TacticalBoard board = new TacticalBoard(
		    Team.getTestTeam(new Color(242, 140, 40), "433", false),
		    Team.getTestTeam(Color.BLUE, "4231", true));
	    WindowFrame window = new WindowFrame(board);
	    window.setVisible(true);
	});
    }
}
