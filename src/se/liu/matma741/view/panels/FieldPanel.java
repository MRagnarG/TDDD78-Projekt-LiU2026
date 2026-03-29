package se.liu.matma741.view.panels;

import se.liu.jonkv82.annotations.BorrowedCode;
import se.liu.matma741.model.Ball;
import se.liu.matma741.model.Listener;
import se.liu.matma741.model.Player;
import se.liu.matma741.model.Positionable;
import se.liu.matma741.model.TacticalBoard;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Displays the field in the center of the window.
 *
 * <p>This panel is responsible for drawing the {@link TacticalBoard},
 * its {@link Player}s, and the {@link Ball}. It also handles mouse
 * interaction for selecting, dragging, and renaming players.</p>
 */
public class FieldPanel extends JComponent implements Listener, MouseListener, MouseMotionListener
{
    private TacticalBoard board;
    private List<Player> boardPlayers = new ArrayList<>();
    private final Ball boardBall;
    private Positionable selectedObject = null;
    private BufferedImage fieldImage = null;
    static final private int FIELD_WIDTH = 960;
    static final private int FIELD_HEIGHT = 596;

    // Start X and Y coordinates to the mouse.
    private int startMouseX;
    private int startMouseY;

    // Start X and Y coordinates to the movable object.
    private int startObjectX;
    private int startObjectY;

    /**
     * Creates the field panel for the given tactical board.
     *
     * @param board the tactical board to display
     */
    public FieldPanel(TacticalBoard board) {
	try {
	    fieldImage = ImageIO.read(getClass().getResource("resources/textured_field.png"));
	} catch (IOException e) {
	    System.err.println("Could not load field image: " + e.getMessage());
	}
	setPreferredSize(new Dimension(FIELD_WIDTH, FIELD_HEIGHT));
	setOpaque(true);
	this.board = board;
	this.boardPlayers.addAll(board.getHomePlayers());
	this.boardPlayers.addAll(board.getAwayPlayers());
	this.boardBall = board.getBall();
	this.addMouseListener(this);
	this.addMouseMotionListener(this);
	board.addListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
	super.paintComponent(g);
	Graphics2D g2 = (Graphics2D) g;

	// Rendering quality
	applyRenderingHints(g2);

	// Draw field image (bottom layer)
	if (fieldImage != null) {
	    g2.drawImage(fieldImage, 0, 0, getWidth(), getHeight(), this);
	}

	// Effects and objects on top
	applyVisualFX(g2);
    }

    @BorrowedCode(source ="ChatGPT")
    private void applyRenderingHints(Graphics2D g2) {
	g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,       RenderingHints.VALUE_ANTIALIAS_ON);
	g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,  RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
	g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,      RenderingHints.VALUE_INTERPOLATION_BICUBIC);
	g2.setRenderingHint(RenderingHints.KEY_RENDERING,          RenderingHints.VALUE_RENDER_QUALITY);
	g2.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING,    RenderingHints.VALUE_COLOR_RENDER_QUALITY);
    }

    @BorrowedCode(source = "ChatGPT")
    private void applyVisualFX(Graphics2D g2) {

	//Vignette
	Point2D center = new Point2D.Float(getWidth() / 2.0f, getHeight() / 2.0f);
	float radius = Math.max(getWidth(), getHeight()) * 0.55f;
	float[] stops  = { 0.35f, 1.0f };
	Color[] colors = {
		new Color(0, 0, 0, 0),    // center: transparent
		new Color(0, 0, 0, 100)   // edges: dark
	};
	g2.setPaint(new RadialGradientPaint(center, radius, stops, colors));
	g2.fillRect(0, 0, getWidth(), getHeight());

	// Paint the players and the ball
	paintPlayers(g2); // Not Borrowed
	paintBall(g2); // Not Borrowed

	//Glow border around the field
	int[] alphas  = { 15, 30, 60, 120 };
	int[] offsets = {  8,  5,  3,   0 };
	for (int i = 0; i < alphas.length; i++) {
	    int o = offsets[i];
	    g2.setColor(new Color(10, 10, 5, alphas[i]));
	    g2.setStroke(new BasicStroke(1.0f + o));
	    g2.drawRect(o, o, getWidth() - o * 2, getHeight() - o * 2);
	}
    }

    /**
     * Paints both teams on the field.
     *
     * @param g2 the graphics context
     */
    private void paintPlayers(Graphics2D g2) {
	List<Player> homePlayers = this.board.getHomePlayers();
	List<Player> awayPlayers = this.board.getAwayPlayers();

	if (homePlayers == null || awayPlayers == null) {
	    System.out.println("Home Team or Away Team is empty");
	    return;
	}

	paintTeam(g2, homePlayers, board.getHomeTeam().getColor());
	paintTeam(g2, awayPlayers, board.getAwayTeam().getColor());
    }

    /**
     * Paints one team and its player labels.
     *
     * @param g2 the graphics context
     * @param players the players to paint
     * @param teamColor the color used for the team tokens
     */
    private void paintTeam(Graphics2D g2, List<Player> players, Color teamColor) {
	Font font = new Font("Arial", Font.BOLD, 9);
	final int nameOffset = 10; // vertical gap between token and player name

	for (Player p : players) {
	    paintToken(g2, p.getXPos(), p.getYPos(), teamColor, p.getHitRange());
	    g2.setFont(font);
	    g2.setColor(Color.WHITE);
	    g2.drawString(p.getName(), p.getXPos() - p.getHitRange(), p.getYPos() + p.getHitRange() + nameOffset);
	    g2.setColor(contrastColor(teamColor));
	    g2.drawString(p.getPositionLabel().name(), p.getXPos() - 7, p.getYPos() + 5);
	}
    }

    /**
     * Paints the ball on the field.
     *
     * @param g2 the graphics context
     */
    private void paintBall(Graphics2D g2){
    	paintToken(g2, boardBall.getXPos(), boardBall.getYPos(), Color.WHITE, board.getBall().getHitRange());
    }

    @BorrowedCode(source = "ChatGPT")
    private static void paintToken(Graphics2D g2, int px, int py, Color teamColor, int rad) {
	int d = rad * 2;
	int x = px - rad;
	int y = py - rad;

	// Matches the base color with the matte board
	Color base = new Color(
		Math.min(255, (int)(teamColor.getRed()   * 0.88f)),
		Math.min(255, (int)(teamColor.getGreen() * 0.88f)),
		Math.min(255, (int)(teamColor.getBlue()  * 0.88f)),
		teamColor.getAlpha()
	);

	// 1. Cast shadow
	g2.setColor(new Color(0, 0, 0, 60));
	g2.fillOval(x + 3, y + 3, d - 1, d - 1);

	// 2. Base disc
	g2.setColor(base); // Apply base color
	g2.fillOval(x, y, d, d);
	Shape saved = g2.getClip();
	g2.clip(new Ellipse2D.Float(x, y, d, d));

	// 3. Top-left light wash
	RadialGradientPaint lightGradient = new RadialGradientPaint(
		new Point2D.Float(px - rad * 0.28f, py - rad * 0.28f),
		rad * 0.95f,
		new float[]{0.0f, 0.70f, 1.0f},
		new Color[]{
			new Color(255, 255, 255, 28),
			new Color(255, 255, 255, 8),
			new Color(255, 255, 255, 0)
		}
	);
	g2.setPaint(lightGradient); // Apply Gradient
	g2.fillOval(x, y, d, d);

	// 4. Lower-right shading
	RadialGradientPaint lowerShade = new RadialGradientPaint(
		new Point2D.Float(px - rad * 0.30f, py - rad * 0.34f),
		rad * 1.0f,
		new float[]{0.62f, 1.0f},
		new Color[]{
			new Color(0, 0, 0, 0),
			new Color(0, 0, 0, 34)
		}
	);
	g2.setPaint(lowerShade); // Apply shade
	g2.fillOval(x, y, d, d);

	// 5. Restrained highlight
	RadialGradientPaint highlight = new RadialGradientPaint(
		new Point2D.Float(px - rad * 0.20f, py - rad * 0.20f),
		rad * 0.22f,
		new float[]{0.0f, 0.45f, 1.0f},
		new Color[]{
			new Color(255, 255, 255, 35),
			new Color(255, 255, 255, 10),
			new Color(255, 255, 255, 0)
		}
	);
	g2.setPaint(highlight); // Apply highlight
	g2.fillOval(x, y, d, d);
	g2.setClip(saved);

	// 6. Outline
	g2.setColor(darken(base, 0.76f)); // Apply outline
	g2.setStroke(new BasicStroke(1.0f));
	g2.drawOval(x, y, d, d);

	// 7. Bottom rim
	g2.setColor(new Color(0, 0, 0, 22));
	g2.drawArc(x + 1, y + 1, d - 2, d - 2, 200, 140);
    }

    @BorrowedCode(source = "ChatGPT")
    private static Color darken(Color c, float factor) {
	return new Color(
		Math.max(0, (int)(c.getRed()   * factor)),
		Math.max(0, (int)(c.getGreen() * factor)),
		Math.max(0, (int)(c.getBlue()  * factor)),
		c.getAlpha() - 100
	);
    }

    @Override public void boardChanged() {
	repaint();
    }

    @Override public void mousePressed(final MouseEvent e) {
	if (boardBall.isInPosition(e.getX(), e.getY())){
	    startDrag(boardBall, e);
	    return;
	}

	if (hasNoPlayers()){
	    return;
	}

	for (Player player : boardPlayers) {
	    if (player.isInPosition(e.getX(), e.getY())) {
		startDrag(player, e);
		return;
	    }
	}

	selectedObject = null;
    }

    @Override public void mouseDragged(final MouseEvent e) {
	if (hasNoPlayers() || selectedObject == null){
	    return;
	}

	int dX = e.getXOnScreen() - startMouseX;
	int dY = e.getYOnScreen() - startMouseY;

	selectedObject.setCoordPosition(startObjectX + dX, startObjectY + dY);

	boardChanged();
    }

    @Override public void mouseReleased(final MouseEvent e) {
	selectedObject = null;
    }

    @Override public void mouseMoved(final MouseEvent e) {}
    @Override public void mouseExited(final MouseEvent e) {}
    @Override public void mouseEntered(final MouseEvent e) {}

    @Override public void mouseClicked(final MouseEvent e) {
	if (hasNoPlayers()){
	    return;
	}

	for (Player player : boardPlayers) {
	    if (player.isInPosition(e.getX(), e.getY())) {
		String input = JOptionPane.showInputDialog("Enter Player's name: ");
		if (input == null) {
		    return; // User pressed Cancel
		}

		if (!input.isBlank()){
		    player.setName(input);
		    boardChanged();
		}
		return;
	    }
	}

    }

    /**
     * Checks whether there are any players to interact with.
     *
     * @return {@code true} if there are no players, otherwise {@code false}
     */
    private boolean hasNoPlayers(){
	return boardPlayers == null || boardPlayers.isEmpty();
    }

    /**
     * Starts dragging the given object by storing the mouse position
     * and the object's original coordinates.
     *
     * @param object the object to drag
     * @param e the mouse event that started the drag
     */
    private void startDrag(Positionable object, final MouseEvent e) {
	selectedObject = object;

	startMouseX = e.getXOnScreen();
	startMouseY = e.getYOnScreen();

	startObjectX = selectedObject.getXPos();
	startObjectY = selectedObject.getYPos();
    }

    /**
     * Returns either black or white depending on which gives better
     * contrast against the given color.
     *
     * @param color the background color
     * @return {@code Color.BLACK} for bright colors, otherwise {@code Color.WHITE}
     */
    @BorrowedCode(source = "ChatGPT")
    public static Color contrastColor(Color color) {
	double brightness =
		0.299 * color.getRed() +
		0.587 * color.getGreen() +
		0.114 * color.getBlue();

	return brightness > 186 ? Color.BLACK : Color.WHITE;
    }
}