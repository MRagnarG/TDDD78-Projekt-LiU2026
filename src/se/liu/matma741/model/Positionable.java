package se.liu.matma741.model;

/**
 * Represents an object that has a position on the field
 * and can be moved and selected by the user.
 * Implemented by {@link Player} and {@link Ball}.
 */
public interface Positionable
{
    int getXPos();
    int getYPos();
    int getHitRange();

    /**
     * Sets the object's coordinate position.
     *
     * @param x the new x-coordinate
     * @param y the new y-coordinate
     */
    void setCoordPosition(int x, int y);


    /**
     * Checks whether the given coordinates are within this object's hit range.
     *
     * @param x the x-coordinate to test
     * @param y the y-coordinate to test
     * @return true if the coordinates are close enough to count as a hit,
     *         otherwise false
     */
    default boolean isInPosition(int x, int y){
        return Math.abs(x - getXPos()) <= getHitRange() &&
               Math.abs(y - getYPos()) <= getHitRange();
    }
}
