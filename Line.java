import java.util.List;

/**
 * Line class represents a line in two-dimensional space, which is defined with two points.
 */
public class Line {
    private Point start;
    private Point end;
    private static final double SMALL_NUMBER = 0.00001;

    /**
     * Constructor for a line given two points.
     * @param start first point
     * @param end second point
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Constructor for a line given the two point's x and y values.
     * @param x1 first point x value
     * @param y1 first point y value
     * @param x2 second point x value
     * @param y2 second point y value
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Calculate the length of the line.
     * @return returns the length of the line
     */
    public double length() {
        double base = Math.abs(this.start.getX() - this.end.getX());
        double height = Math.abs(this.start.getY() - this.end.getY());
        return Math.sqrt(Math.pow(base, 2) + Math.pow(height, 2));
    }

    /**
     * A method that receives a line and returns a point that is the middle of the line.
     * @return the middle point
     */
    public Point middle() {
        double xAv = (this.start.getX() + this.end.getX()) / 2;
        double yAv = (this.start.getY() + this.end.getY()) / 2;
        return new Point(xAv, yAv);
    }

    /**
     * Get method for start point.
     * @return returns start.
     */
    public Point start() {
        return this.start;
    }

    /**
     * Get method for end point.
     * @return returns end.
     */
    public Point end() {
        return this.end;
    }

    /**
     * Method that will check if two lines are intersecting.
     * @param other the second line
     * @return true if they are intersecting, false otherwise.
     */
    public boolean isIntersecting(Line other) {
        // if lines are the same
        if (this.equals(other)) {
            return false; // same line doesnt count as intersection
        }

        // collinear overlapping segments(i had a lot of trouble with it so made a special function for it)
        if (areCollinearWithOverlap(other)) {
            return true;
        }

        // using intersectionWith to find intersection point
        Point intersection = intersectionWith(other);
        return intersection != null;
    }

    /**
     * Checks if 3 lines intersect with each other.
     * @param other1 second line
     * @param other2 third line
     * @return return true if they all intersect, false otherwise
     */
    public boolean isIntersecting(Line other1, Line other2) {
        return this.isIntersecting(other1) && this.isIntersecting(other2) && other1.isIntersecting(other2);
    }

    private boolean areCollinearWithOverlap(Line other) {
        boolean thisIsVertical = Math.abs(this.start.getX() - this.end.getX()) < SMALL_NUMBER;
        boolean otherIsVertical = Math.abs(other.start.getX() - other.end.getX()) < SMALL_NUMBER;
        boolean thisIsHorizontal = Math.abs(this.start.getY() - this.end.getY()) < SMALL_NUMBER;
        boolean otherIsHorizontal = Math.abs(other.start.getY() - other.end.getY()) < SMALL_NUMBER;
        Double thisSlope = null;
        if (!thisIsVertical) {
            thisSlope = (this.end.getY() - this.start.getY()) / (this.end.getX() - this.start.getX());
        }
        Double otherSlope = null;
        if (!otherIsVertical) {
            otherSlope = (other.end.getY() - other.start.getY()) / (other.end.getX() - other.start.getX());
        }
        Double thisYIntercept = null;
        if (!thisIsVertical) {
            thisYIntercept = this.start.getY() - thisSlope * this.start.getX();
        }
        Double otherYIntercept = null;
        if (!otherIsVertical) {
            otherYIntercept = other.start.getY() - otherSlope * other.start.getX();
        }
        //heck if lines are collinear
        if (thisIsVertical && otherIsVertical
                && Math.abs(this.start.getX() - other.start.getX()) < SMALL_NUMBER) {
            double thisMinY = Math.min(this.start.getY(), this.end.getY());
            double thisMaxY = Math.max(this.start.getY(), this.end.getY());
            double otherMinY = Math.min(other.start.getY(), other.end.getY());
            double otherMaxY = Math.max(other.start.getY(), other.end.getY());

            return thisMaxY > otherMinY && thisMinY < otherMaxY;
        }

        if (thisIsHorizontal && otherIsHorizontal
                && Math.abs(this.start.getY() - other.start.getY()) < SMALL_NUMBER) {
            double thisMinX = Math.min(this.start.getX(), this.end.getX());
            double thisMaxX = Math.max(this.start.getX(), this.end.getX());
            double otherMinX = Math.min(other.start.getX(), other.end.getX());
            double otherMaxX = Math.max(other.start.getX(), other.end.getX());

            return thisMaxX > otherMinX && thisMinX < otherMaxX;
        }

        if (!thisIsVertical && !otherIsVertical
                && Math.abs(thisSlope - otherSlope) < SMALL_NUMBER
                && Math.abs(thisYIntercept - otherYIntercept) < SMALL_NUMBER) {
            double thisMinX = Math.min(this.start.getX(), this.end.getX());
            double thisMaxX = Math.max(this.start.getX(), this.end.getX());
            double otherMinX = Math.min(other.start.getX(), other.end.getX());
            double otherMaxX = Math.max(other.start.getX(), other.end.getX());

            return thisMaxX > otherMinX && thisMinX < otherMaxX;
        }

        return false;
    }

    /**
     * Find the point in which two lines intersect.
     * @param other the second line to find intersection with.
     * @return the Point in which they intersect, or null if they don't intersect
     */
    public Point intersectionWith(Line other) {
        // Calculate properties on-demand
        boolean thisIsVertical = Math.abs(this.start.getX() - this.end.getX()) < SMALL_NUMBER;
        boolean otherIsVertical = Math.abs(other.start.getX() - other.end.getX()) < SMALL_NUMBER;
        boolean thisIsHorizontal = Math.abs(this.start.getY() - this.end.getY()) < SMALL_NUMBER;
        boolean otherIsHorizontal = Math.abs(other.start.getY() - other.end.getY()) < SMALL_NUMBER;

        Double thisSlope = null;
        if (!thisIsVertical) {
            thisSlope = (this.end.getY() - this.start.getY()) / (this.end.getX() - this.start.getX());
        }
        Double otherSlope = null;
        if (!otherIsVertical) {
            otherSlope = (other.end.getY() - other.start.getY()) / (other.end.getX() - other.start.getX());
        }
        Double thisYIntercept = null;
        if (!thisIsVertical) {
            thisYIntercept = this.start.getY() - thisSlope * this.start.getX();
        }
        Double otherYIntercept = null;
        if (!otherIsVertical) {
            otherYIntercept = other.start.getY() - otherSlope * other.start.getX();
        }
        //check if lines are the same
        if (this.equals(other) || areCollinearWithOverlap(other)) {
            return null;
        }

        if (thisIsVertical && otherIsVertical) {
            if (Math.abs(this.start.getX() - other.start.getX()) < SMALL_NUMBER) {
                double thisMinY = Math.min(this.start.getY(), this.end.getY());
                double thisMaxY = Math.max(this.start.getY(), this.end.getY());
                double otherMinY = Math.min(other.start.getY(), other.end.getY());
                double otherMaxY = Math.max(other.start.getY(), other.end.getY());

                if (thisMaxY >= otherMinY && thisMinY <= otherMaxY) {
                    // return  intersection point
                    double intersectionY = Math.max(thisMinY, otherMinY);
                    return new Point(this.start.getX(), intersectionY);
                }
            }
            return null;
        }

        //  lines are horizontal with the same y
        if (thisIsHorizontal && otherIsHorizontal) {
            if (Math.abs(this.start.getY() - other.start.getY()) < SMALL_NUMBER) {
                // Check for overlap
                double thisMinX = Math.min(this.start.getX(), this.end.getX());
                double thisMaxX = Math.max(this.start.getX(), this.end.getX());
                double otherMinX = Math.min(other.start.getX(), other.end.getX());
                double otherMaxX = Math.max(other.start.getX(), other.end.getX());

                if (thisMaxX >= otherMinX && thisMinX <= otherMaxX) {
                    // return the intersection point
                    double intersectionX = Math.max(thisMinX, otherMinX);
                    return new Point(intersectionX, this.start.getY());
                }
            }
            return null;
        }

        //parallel lines
        if (!thisIsVertical && !otherIsVertical) {
            if (Math.abs(thisSlope - otherSlope) < SMALL_NUMBER) {
                if (Math.abs(thisYIntercept - otherYIntercept) < SMALL_NUMBER) {
                    double thisMinX = Math.min(this.start.getX(), this.end.getX());
                    double thisMaxX = Math.max(this.start.getX(), this.end.getX());
                    double otherMinX = Math.min(other.start.getX(), other.end.getX());
                    double otherMaxX = Math.max(other.start.getX(), other.end.getX());

                    if (thisMaxX >= otherMinX && thisMinX <= otherMaxX) {
                        double intersectionX = Math.max(thisMinX, otherMinX);
                        double intersectionY = thisSlope * intersectionX + thisYIntercept;
                        return new Point(intersectionX, intersectionY);
                    }
                }
                return null;
            }
        }

        //calculate inteercection point for not parallell
        double x, y;

        if (thisIsVertical) {
            x = this.start.getX();
            y = otherSlope * x + otherYIntercept;
        } else if (otherIsVertical) {
            x = other.start.getX();
            y = thisSlope * x + thisYIntercept;
        } else {
            // Neither line is vertical, calculate intersection
            x = (otherYIntercept - thisYIntercept) / (thisSlope - otherSlope);
            y = thisSlope * x + thisYIntercept;
        }

        Point intersection = new Point(x, y);

        // Check if the intersection point is on both line segments
        if (isPointOnLine(intersection) && other.isPointOnLine(intersection)) {
            return intersection;
        }

        return null;
    }

    /**
     *  method to check if a point is on a line segment.
     * @param point the point to check
     * @return true if the point is on the line, false otherwise
     */
    private boolean isPointOnLine(Point point) {
        double minX = Math.min(start.getX(), end.getX());
        double maxX = Math.max(start.getX(), end.getX());
        double minY = Math.min(start.getY(), end.getY());
        double maxY = Math.max(start.getY(), end.getY());

        return point.getX() >= minX - SMALL_NUMBER && point.getX() <= maxX + SMALL_NUMBER
                && point.getY() >= minY - SMALL_NUMBER && point.getY() <= maxY + SMALL_NUMBER;
    }

    /**
     * Checks if two lines are equal.
     * @param other the second line to check.
     * @return True if they are equal false otherwise
     */
    public boolean equals(Line other) {
        return (this.start.equals(other.start) && this.end.equals(other.end))
                || (this.start.equals(other.end) && this.end.equals(other.start));
    }

    /**
     *  If this line does not intersect with the rectangle, return null.
     *    // Otherwise, return the closest intersection point to the
     *    // start of the line.
     * @param rect the rectangle
     * @return returns cloest intersection point
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        // Get all intersection points with the rectangle
        List<Point> intersections = rect.intersectionPoints(this);

        // If no intersections, return null
        if (intersections == null || intersections.isEmpty()) {
            return null;
        }

        // Find the closest intersection to the start point
        Point closestPoint = null;
        double minDistance = Double.MAX_VALUE;

        for (Point p : intersections) {
            double distance = this.start().distance(p);
            if (distance < minDistance) {
                minDistance = distance;
                closestPoint = p;
            }
        }

        return closestPoint;
    }
}