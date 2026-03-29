package se.liu.matma741.model;

/**
 * Represents the ball on the tactical field.
 *
 * <p>The ball implements {@link Positionable}, which means it has a
 * position on the field and can be selected and moved by the user.</p>
 */
public class Ball implements Positionable
{
    private int xPos;
    private int yPos;

    /**
     * Hit range in pixels used for mouse interaction.
     */
    private static final int HIT_RANGE = 5;

    /**
     * Creates a ball.
     */
    public Ball(){}

    @Override public int getXPos() {
	return xPos;
    }

    @Override public int getYPos() {
	return yPos;
    }

    @Override public int getHitRange() {
	return HIT_RANGE;
    }

    @Override public void setCoordPosition(final int x, final int y) {
	this.xPos = x;
	this.yPos = y;
    }
}
