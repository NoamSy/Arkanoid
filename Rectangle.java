import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Rectangle shape class.
 */
public class Rectangle {
    private Point upperLeft;
    private double width;
    private double height;
    private Color color;
    /**
     * Constructor for Rectangle.
     *
     * @param upperLeft the upperLeft point.
     * @param width     the width.
     * @param height    the height.
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
        this.color = Color.gray;
    }

    /**
     * setter color.
     * @param c color
     */
    public void setColor(Color c) {
        this.color = c;
    }

    /**
     * Collor getter.
     * @return the color.
     */
    public Color getColor() {
        return this.color;
    }
    /**
     * Return a (possibly empty) List of intersection points
     *    // with the specified line.
     * @param line the line to check intersections with
     * @return returns a list that contains all intersections
     */
    public List<Point> intersectionPoints(Line line) {
        Point upperLeft = this.getUpperLeft();
        Point upperRight = new Point(upperLeft.getX() + this.getWidth(), upperLeft.getY());
        Point lowerLeft = new Point(upperLeft.getX(), upperLeft.getY() + this.getHeight());
        Point lowerRight = new Point(upperLeft.getX() + this.getWidth(), upperLeft.getY() + this.getHeight());

        // Create lines for the four sides of the rectangle
        Line topLine = new Line(upperLeft, upperRight);
        Line bottomLine = new Line(lowerLeft, lowerRight);
        Line leftLine = new Line(upperLeft, lowerLeft);
        Line rightLine = new Line(upperRight, lowerRight);

        List<Point> intersections = new ArrayList<>();

        if (line.isIntersecting(topLine)) {
            intersections.add(line.intersectionWith(topLine));
        }
        if (line.isIntersecting(bottomLine)) {
            intersections.add(line.intersectionWith(bottomLine));
        }
        if (line.isIntersecting(leftLine)) {
            intersections.add(line.intersectionWith(leftLine));
        }
        if (line.isIntersecting(rightLine)) {
            intersections.add(line.intersectionWith(rightLine));
        }

        if (intersections.isEmpty()) {
            return null;
        }
        return intersections;
    }

    /**
     * width getter.
     * @return Return the width
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * height getter.
     * @return Return the height
     */
    public double getHeight() {
        return this.height;
    }

    /**
     * Returns the upper-left point of the rectangle.
     * @return returns the upper-left.
     */
    public Point getUpperLeft() {
        return this.upperLeft;
    }

    /**
     * Setter for upperleft.
     * @param r the point to be
     */
    public void setUpperLeft(Point r) {
        this.upperLeft = r;
    }
}