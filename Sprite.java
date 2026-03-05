import biuoop.DrawSurface;

/**
 * Sprite interface.
 */
public interface Sprite {
    // draw the sprite to the screen

    /**
     * function to draw the shape.
     * @param d drawsurface.
     */
    void drawOn(DrawSurface d);
    // notify the sprite that time has passed

    /**
     * function to manage movement.
     */
    void timePassed();
}
