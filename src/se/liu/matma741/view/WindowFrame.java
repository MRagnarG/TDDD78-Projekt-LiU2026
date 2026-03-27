package se.liu.matma741.view;

import se.liu.matma741.model.Team;
import se.liu.matma741.view.panels.MainPanel;
import se.liu.matma741.view.panels.RightPanel;
import se.liu.matma741.model.TacticalBoard;

import javax.swing.*;
import java.awt.*;

public class WindowFrame extends JFrame
{
    private static final int WINDOW_WIDTH = 1280;
    private static final int WINDOW_HEIGHT = 720;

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

    public static void main(String[] args) {
	SwingUtilities.invokeLater(() -> {
	    TacticalBoard board = new TacticalBoard(
		    Team.getTestTeam(new Color(242, 140, 40), "352", false),
		    Team.getTestTeam(Color.BLUE, "41212", true));
	    WindowFrame window = new WindowFrame(board);
	    window.setVisible(true);
	});
    }
}
