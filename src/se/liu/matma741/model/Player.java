package se.liu.matma741.model;

/**
 * Represents a player on the {@link TacticalBoard}. It implements
 * {@link Positionable},so it has x-coordinate and y-coordinate
 * position and can be moved by the user. Every player have it's
 * own {@link Position} that is based on the {@link Formation},
 * used by the player's {@link Team}. Each player has it's own name.
 */
public class Player implements Positionable
{
    private String   name;
    private Position positionLabel = null; // set by Formation.applyPositions, read-only in the UI
    private int  xPos;
    private int  yPos;
    private static final int HIT_RANGE = 15; // Range to be considered a "hit" with the mouse.

    public Player(final String name) {
	this.name = name;
    }

    public String getName()            { return name; }
    public void   setName(String name) { this.name = name; }

    // Used to set and get the positionLabel of a player.
    public Position getPositionLabel() { return positionLabel; }
    public void setPositionLabel(final Position label) { this.positionLabel = label; }

    @Override public int getXPos() { return xPos; }
    @Override public int getYPos() { return yPos; }
    @Override public int getHitRange() {
	return HIT_RANGE;
    }

    @Override public void setCoordPosition(final int x, final int y) {
	this.xPos = x;
	this.yPos = y;
    }

    @Override public String toString() {
	return "Player{name='" + name + "', label=" + positionLabel + '}';
    }
}
