package se.liu.matma741.model;

/**
 * Represents the boll of the 2D Field. It implements
 * {@link Positionable}, so it has an x-coordinate and
 * y-coordinate position and can be moved by the user.
 */
public class Boll implements Positionable
{
    // Boll coordinate position
    private int xPos;
    private int yPos;
    private static final int HIT_RANGE = 5; // Range to be considered a "hit" with the mouse.

    public Boll(){}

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
