import biuoop.DrawSurface;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * block class.
 */
public class Block implements  Collidable, Sprite, HitNotifier {
    private List<HitListener> hitListeners;
    private Rectangle block;
    /**
     * Constructor for block.
     * @param block the block
     */
    public Block(Rectangle block) {
        this.block = block;
        hitListeners = new ArrayList<HitListener>();
    }

    /**
     * add to game.
     * @param g the game
     */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
    /**
     * timepassed func.
     */
    public void timePassed() {
        return;
    }

    /**
     * Notifiy.
     * @param hitter
     */
    private void  notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<HitListener>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }
    /**
     * Add hl as a listener to hit events.
     * @param hl
     */
    @Override
    public void addHitListener(HitListener hl) {
        hitListeners.add(hl);
    }
    /**
     *     // Remove hl from the list of listeners to hit events.
     * @param hl
     */
    @Override
    public void removeHitListener(HitListener hl) {
        hitListeners.remove(hl);
    }
    /**
     * drawn.
     * @param surface surface
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(block.getColor());
        surface.fillRectangle((int) block.getUpperLeft().getX(), (int) block.getUpperLeft().getY(),
                (int) block.getWidth(), (int) block.getHeight());
        surface.setColor(Color.black);
        surface.drawRectangle((int) block.getUpperLeft().getX(), (int) block.getUpperLeft().getY(),
                (int) block.getWidth(), (int) block.getHeight());
    }

    /**
     * getter for the block.
     * @return returns the block
     */
    public Rectangle getCollisionRectangle() {
        return this.block;
    }

    /**
     * Check if two balls have same color.
     * @param ball
     * @return returns true if they're equal, false otherwise.
     */
    public boolean ballColorMatch(Ball ball) {
        if (this.block.getColor().equals(ball.getColor())) {
            return true;
        }
        return false;
    }

    /**
     * remove from game.
     * @param game
     */
    public void removeFromGame(Game game) {
        game.removeSprite((Sprite) this);
        game.removeCollidable((Collidable) this);
        this.hitListeners.clear();
    }
    /**
     * // Notify the object that we collided with it at collisionPoint with
     *    // a given velocity.
     *    // The return is the new velocity expected after the hit (based on
     *    // the force the object inflicted on us).
     * @param collisionPoint collision point
     * @param currentVelocity current velocity
     * @param hitter ball that hits
     * @return return the velocity.
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();

        double x = collisionPoint.getX();
        double y = collisionPoint.getY();
        if (!ballColorMatch(hitter)) {
            this.notifyHit(hitter);
        }
        double left = block.getUpperLeft().getX();
        double right = left + block.getWidth();
        double top = block.getUpperLeft().getY();
        double bottom = top + block.getHeight();

        boolean hitVertical = Math.abs(x - left) <= 1 || Math.abs(x - right) <= 1;
        boolean hitHorizontal = Math.abs(y - top) <= 1 || Math.abs(y - bottom) <= 1;

        if (hitVertical) {
            dx = -dx;
        }
        if (hitHorizontal) {
            dy = -dy;
        }

        return new Velocity(dx, dy);
    }

}
