package se.liu.matma741.model;

/**
 * Represents a player on the {@link TacticalBoard}.
 *
 * <p>A player implements {@link Positionable}, which means it has a
 * position on the field and can be selected and moved by the user.
 * Each player also has a name and a {@link Position} label assigned
 * from the team's current {@link Formation}.</p>
 */
public class Player implements Positionable
{
    private String   name;
    private Position positionLabel = null; // set by Formation.applyPositions, read-only in the UI
    private int  xPos;
    private int  yPos;

    /**
     * Hit range in pixels used for mouse interaction.
     */
    private static final int HIT_RANGE = 15;

    /**
     * Creates a player with the given name.
     *
     * @param name the player's name
     */
    public Player(final String name) {
	this.name = name;
    }

    /**
     * Returns the player's name.
     *
     * @return the player's name
     */
    public String getName()            { return name; }

    /**
     * Sets the player's name.
     *
     * @param name the new player name
     */
    public void   setName(String name) { this.name = name; }

    /**
     * Returns the player's position label.
     *
     * @return the assigned position label, or null if none has been set
     */
    public Position getPositionLabel() { return positionLabel; }

    /**
     * Sets the player's position label.
     *
     * @param label the new position label
     */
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
