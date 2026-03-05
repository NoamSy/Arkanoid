import biuoop.DrawSurface;
import java.awt.Color;

/**
 * A Sprite that displays the current score.
 */
public class ScoreIndicator implements Sprite {
    private Counter score;
    private int x;
    private int y;

    /**
     * @param score the shared score counter
     * @param x the x‐coordinate to draw the text
     * @param y the y‐coordinate to draw the text
     */
    public ScoreIndicator(Counter score, int x, int y) {
        this.score = score;
        this.x = x;
        this.y = y;
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawText(x, y, "Score: " + this.score.getValue(), 15);
    }

    @Override
    public void timePassed() {
        // nothing to update here; the counter changes elsewhere
    }
}
