/**
 *  interface will be used by things that can be collided with.
 */
public interface Collidable {
    /**
     * Return the "collision shape" of the object.
     * @return rethr the collision
     */
    Rectangle getCollisionRectangle();

    /**
     * // Notify the object that we collided with it at collisionPoint with
     *     // a given velocity.
     *     // The return is the new velocity expected after the hit (based on
     *     // the force the object inflicted on us).
     * @param collisionPoint collision point
     * @param currentVelocity current velocity
     * @param hitter ball that hits.
     * @return returns new velocity expected after hit.
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}
