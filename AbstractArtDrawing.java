import biuoop.GUI;
import biuoop.DrawSurface;

import java.awt.Color;
import java.util.Random;
/**
 * AbstractArtDrawing class generates random lines and shows them on a GUI.
 * It detects intersections between lines and marks them with red circles,
 * and also highlights the middle points of each line in blue.
 */
public class AbstractArtDrawing {

    private static final int AMOUNT_OF_LINES = 10;
    private static final int X_SCREEN_SIZE = 1000;
    private static final int Y_SCREEN_SIZE = 800;
    /**
     * generates a random line.
     * @return the generated line
     */
    public Line generateRandomLine() {
        Random rand = new Random();
        //get random parameters for the lines
        int xStart = rand.nextInt(X_SCREEN_SIZE);
        int yStart = rand.nextInt(Y_SCREEN_SIZE);
        int xEnd = rand.nextInt(X_SCREEN_SIZE);
        int yEnd = rand.nextInt(Y_SCREEN_SIZE);
        //create the line with constructor
        Line generatedLine = new Line(xStart, yStart, xEnd, yEnd);
        return generatedLine;
    }

    /**
     * The method colors the triangle in which 3 lines intersect with green color.
     * @param l1 first line
     * @param l2 second line
     * @param l3 third line
     * @param d the drawsurface that will make changed to GUI
     */
    public void drawTriangular(Line l1, Line l2, Line l3, DrawSurface d) {
        Point firstInter = l1.intersectionWith(l2);
        Point secondInter = l1.intersectionWith(l3);
        Point thirdInter = l2.intersectionWith(l3);
        d.setColor(Color.GREEN);
        d.drawLine((int) firstInter.getX(), (int) firstInter.getY(), (int) secondInter.getX(),
                (int) secondInter.getY());
        d.drawLine((int) firstInter.getX(), (int) firstInter.getY(), (int) thirdInter.getX(), (int) thirdInter.getY());
        d.drawLine((int) thirdInter.getX(), (int) thirdInter.getY(), (int) secondInter.getX(),
                (int) secondInter.getY());
    }

    /**
     * Method that will paint the middle of a line in a blue circle.
     * @param l the line
     * @param d the drawsurface that will make changed to GUI
     */
    public void drawMiddleOfLine(Line l, DrawSurface d) {
        //get middle point of line
        Point mid = l.middle();
        d.setColor(Color.blue);
        d.fillCircle((int) mid.getX(), (int) mid.getY(), 3);
        //create circle
    }

    /**
     * Method that will paint a line in the GUI.
     * @param l the line
     * @param d the drawsurface that will make changed to GUI
     */
    public void drawLine(Line l, DrawSurface d) {
        //add the line to screen
        d.setColor(Color.black);
        d.drawLine((int) l.start().getX(), (int) l.start().getY(), (int)  l.end().getX(), (int) l.end().getY());
        //draw also the middle of the line after creation
        drawMiddleOfLine(l, d);
    }

    /**
     * in the main method I will create the lines and make the circles and green lines as needed.
     * @param args not using args for this assignment
     */
    public static void main(String[] args) {
        AbstractArtDrawing example = new AbstractArtDrawing();

        Line[] linesArray = new Line[AMOUNT_OF_LINES];
        GUI gui = new GUI("10 Lines", X_SCREEN_SIZE, Y_SCREEN_SIZE);
        DrawSurface d = gui.getDrawSurface();

        //create 10 lines
        for (int i = 0; i < AMOUNT_OF_LINES; i++) {
            //save generated line to array ;D
            linesArray[i] = example.generateRandomLine();
        }
        for (int i = 0; i < AMOUNT_OF_LINES; i++) {
            //draw the line and the middle of it using a blue circle
            example.drawLine(linesArray[i], d);
        }
        for (int i = 0; i < AMOUNT_OF_LINES; i++) {
            for (int j = 0; j < AMOUNT_OF_LINES; j++) {
                for (int k = 0; k < AMOUNT_OF_LINES; k++) {
                    //cannot have the same lines
                    if (i == k || j == k || j == i) {
                        break;
                    }
                    if (linesArray[i].isIntersecting(linesArray[j], linesArray[k])) {
                        example.drawTriangular(linesArray[i], linesArray[j], linesArray[k], d);
                    }
                }
            }
        }
        //red circles for intersections
        for (int i = 0; i < AMOUNT_OF_LINES; i++) {
            for (int j = 0; j < AMOUNT_OF_LINES; j++) {
                //break if its the same line
                if (i == j) {
                    break;
                }
                // check if they intersect
                if (linesArray[i].isIntersecting(linesArray[j])) {
                    // get the point of intersection
                    Point intersectionPoint = linesArray[i].intersectionWith(linesArray[j]);
                    d.setColor(Color.red);
                    //place point in point of intersection :D
                    d.fillCircle((int) intersectionPoint.getX(), (int) intersectionPoint.getY(), 3);
                }
            }
        }

        gui.show(d);
    }
}