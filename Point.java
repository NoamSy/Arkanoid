/**
 * The Point class represents a point in a two-dimensional coordinate system.
 */

public class Point {
    private double x;
    private double y;

    /**
     * Creates a Point given x and y.
     * @param x is the x-coordinate
     * @param y is the y-coordinate
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Finds the distance between two points.
     * @param other the second points
     * @return returns the distance
     */
    public double distance(Point other) {
        return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
    }

    /**
     * Checks if two points are the same, returns true if they are.
     * @param other the second points
     * @return returns true if they are equal false otherwise.
     */
    public boolean equals(Point other) {
        return this.x == other.x && this.y == other.y;
    }

    /**
     * Get method for x.
     * @return returns x
     */
    public double getX() {
        return this.x;
    }
    /**
     * Get method for y.
     * @return returns y
     */
    public double getY() {
        return this.y;
    }
}
