package se.liu.matma741.view;

import se.liu.matma741.model.Team;
import se.liu.matma741.view.panels.MainPanel;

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

	MainPanel main = new MainPanel(board);
	this.add(main, BorderLayout.CENTER);

	setVisible(true);
    }

    public static void main(String[] args) {
	SwingUtilities.invokeLater(() -> {
	    TacticalBoard board = new TacticalBoard(Team.getTestTeam(1), Team.getTestTeam(2));
	    WindowFrame window = new WindowFrame(board);
	    window.setVisible(true);
	});
    }
}
