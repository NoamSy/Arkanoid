/**
 * info of collisions.
 */
public class CollisionInfo {
    private Point collisionPoint;
    private Collidable collisionObject;

    /**
     * constructor.
     * @param collisionPoint point
     * @param collisionObject object
     */
    public CollisionInfo(Point collisionPoint, Collidable collisionObject) {
        this.collisionPoint = collisionPoint;
        this.collisionObject = collisionObject;
    }

    /**
     * getter for point.
     * @return returns point
     */
    public Point collisionPoint() {
        return this.collisionPoint;
    }

    /**
     * getter for object.
     * @return returns object.
     */
    public Collidable collisionObject() {
        return this.collisionObject;
    }
}
