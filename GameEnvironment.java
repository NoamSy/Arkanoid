import java.util.ArrayList;
import java.util.List;

/**
 * class that contains collections.
 */
public class GameEnvironment {
    private List<Collidable> objects;

    /**
     * constructor.
     * @param objects the objects to be applied.
     */
    public GameEnvironment(ArrayList<Collidable> objects) {
        this.objects = objects;
    }
    /**
     * constructor.
     */
    public GameEnvironment() {
        this.objects = new ArrayList<Collidable>();
    }
    /**
     * remove a collidable.
     * @param c collidable to be removed
     */
    public void removeCollidable(Collidable c) {
        objects.remove(c);
    }
    /**
     * add object to the List.
     * @param c the object to add.
     */
    public void addCollidable(Collidable c) {
        objects.add(c);
    }

        /**
         *  // Assume an object moving from line.start() to line.end().
         *    // If this object will not collide with any of the collidables
         *    // in this collection, return null. Else, return the information
         *    // about the closest collision that is going to occur.
         * @param trajectory the line
         * @return returns as specified.
         */
        public CollisionInfo getClosestCollision(Line trajectory) {
            Point closestPoint = null;
            Collidable closestCollidable = null;
            double minDistance = Double.MAX_VALUE;

            // Check all collidables
            for (Collidable c : objects) {
                Point intersection = trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle());
                if (intersection != null) {
                    double distance = trajectory.start().distance(intersection);
                    if (distance < minDistance) {
                        minDistance = distance;
                        closestPoint = intersection;
                        closestCollidable = c;
                    }
                }
            }

            if (closestPoint == null) {
                return null;
            }
            return new CollisionInfo(closestPoint, closestCollidable);
        }
}
