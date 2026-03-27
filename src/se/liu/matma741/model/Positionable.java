package se.liu.matma741.model;

/**
 * Represents an object that has a position on the field
 * and can be moved and selected by the user.
 * Implemented by Player and Boll.
 */
public interface Positionable
{
    int getX();
    int getY();
    void setCoordPosition(int x, int y);

    /**
     * Returns true if the given coordinates are close enough
     * to this object's position to be considered a hit.
     *
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the position matches, false otherwise
     */
    boolean isInPosition(int x, int y);
}
