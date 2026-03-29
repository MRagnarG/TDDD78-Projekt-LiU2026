package se.liu.matma741.model;

/**
 * Represents an object that has a position on the field
 * and can be moved and selected by the user.
 * Implemented by {@link Player} and {@link Boll}.
 */
public interface Positionable
{
    int getXPos();
    int getYPos();
    int getHitRange();

    /**
     * Used to set the object coordinate position.
     * @param x x-coordinate of the new positon
     * @param y y-coordinate of the new positon
     */
    void setCoordPosition(int x, int y);


    /**
     * Returns true if the given coordinates are close enough
     * to this object's position to be considered a hit. Made
     * default so it doesn't need to be overrided by every
     * class.
     *
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the position matches, false otherwise
     */
    default boolean isInPosition(int x, int y){
        return Math.abs(x - getXPos()) <= getHitRange() &&
               Math.abs(y - getYPos()) <= getHitRange();
    };
}
