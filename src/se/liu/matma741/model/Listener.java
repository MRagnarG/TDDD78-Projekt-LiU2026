package se.liu.matma741.model;

/**
 * Listener interface for objects that should be notified when the
 * tactical board changes.
 */
public interface Listener
{
    /**
     * Called when the state of the tactical board has changed.
     */
    void boardChanged();
}
