package se.liu.matma741.view.panels;

import se.liu.matma741.model.Player;
import se.liu.matma741.view.TacticalBoard;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;

public class FieldPanel extends JPanel
{
    private TacticalBoard board;
    private BufferedImage fieldImage = null;
    static final private int FIELD_WIDTH = 960;
    static final private int FIELD_HEIGHT = 596;

    public FieldPanel(TacticalBoard board) {
	try {
	    fieldImage = ImageIO.read(getClass().getResource("textured_field.png"));
	} catch (IOException e) {
	    System.err.println("Could not load field image: " + e.getMessage());
	}
	setPreferredSize(new Dimension(FIELD_WIDTH, FIELD_HEIGHT));
	setOpaque(true);
	this.board = board;
    }

    @Override
    protected void paintComponent(Graphics g) {
	super.paintComponent(g);

	Graphics2D g2 = (Graphics2D) g;

	// Rendering quality
	g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
			    RenderingHints.VALUE_ANTIALIAS_ON);
	g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
			    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
	g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
			    RenderingHints.VALUE_INTERPOLATION_BICUBIC);
	g2.setRenderingHint(RenderingHints.KEY_RENDERING,
			    RenderingHints.VALUE_RENDER_QUALITY);
	g2.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING,
			    RenderingHints.VALUE_COLOR_RENDER_QUALITY);

	// Draw field image (bottom layer)
	if (fieldImage != null) {
	    g2.drawImage(fieldImage, 0, 0, getWidth(), getHeight(), this);
	}

	// Effects on top
	applyVisualFX(g2);
    }

    private void applyVisualFX(Graphics2D g2) {

	//Vignette (darkens edges, draws focus to center)
	Point2D center = new Point2D.Float(getWidth() / 2.0f, getHeight() / 2.0f);
	float radius = Math.max(getWidth(), getHeight()) * 0.55f;
	float[] stops  = { 0.35f, 1.0f };
	Color[] colors = {
		new Color(0, 0, 0, 0),    // center: transparent
		new Color(0, 0, 0, 100)   // edges: dark
	};
	g2.setPaint(new RadialGradientPaint(center, radius, stops, colors));
	g2.fillRect(0, 0, getWidth(), getHeight());

	// Paint the players
	paintPlayers(g2);

	//Glow border around the field
	int[] alphas  = { 15, 35, 60, 120 };
	int[] offsets = {  8,  5,  3,   0 };
	for (int i = 0; i < alphas.length; i++) {
	    int o = offsets[i];
	    g2.setColor(new Color(10, 10, 5, alphas[i]));
	    g2.setStroke(new BasicStroke(1.0f + o));
	    g2.drawRect(o, o, getWidth() - o * 2, getHeight() - o * 2);
	}
    }

    private void paintPlayers(Graphics2D g2){
	int size = 10;
	List<Player> homePlayers = this.board.getHomePlayers();
	List<Player> awayPlayers = this.board.getAwayPlayers();

	if (homePlayers == null || awayPlayers == null) {
	    System.out.println("Home Team or Away Team is empty");
	    return;
	}

	for (Player homePlayer : homePlayers){
	    g2.setColor(this.board.getHomeTeam().getColor());
	    g2.fillOval(homePlayer.getX() - size/2, homePlayer.getY() - size/2, size, size);
	}

	for (Player awayPlayer : awayPlayers){
	    g2.setColor(this.board.getAwayTeam().getColor());
	    g2.fillOval(awayPlayer.getX() - size/2, awayPlayer.getY() - size/2, size, size);
	}
    }
}