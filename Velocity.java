/**
 * Velocity specifies the change in position on the `x` and the `y` axes.
 */
public class Velocity {
   private double dx, dy;

    /**
     * constructor for Velocity.
     * @param dx the x
     * @param dy the y
     */
   public Velocity(double dx, double dy) {
       this.dx = dx;
       this.dy = dy;
   }

    /**
     * method to create a velocity using angle and speed.
     * @param angle the angle
     * @param speed the speed
     * @return the new velocity
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double radians = Math.toRadians(angle - 90); // convert degrees to radians
        double dx = speed * Math.cos(radians);
        double dy = speed * Math.sin(radians);
        return new Velocity(dx, dy);
    }
        /**
         * getter method for dx.
         * @return returns dx
         */
    public double getDx() {
       return this.dx;
    }

    /**
     * getter method for dy.
     * @return returns dy.
     */
    public double getDy() {
       return this.dy;
    }
    /**
     * Take a point with position (x,y) and return a new point with position (x+dx, y+dy).
     * @param p the point
     * @return the new point
     */
   public Point applyToPoint(Point p) {
       return new Point(p.getX() + this.dx, p.getY() + this.dy);
   }

}
