import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

/**
 * Class for paddle.
 */
public class Paddle implements Collidable, Sprite {
    private KeyboardSensor keyboard;
    private Block block;

    /**
     * constructor.
     *
     * @param block block
     * @param keyb  the keyboard sensor.
     */
    public Paddle(Block block, KeyboardSensor keyb) {
        this.block = block;
        this.keyboard = keyb;
    }

    /**
     * move left, wrap to right if out of bounds.
     */
    public void moveLeft() {
        Rectangle rec = this.getCollisionRectangle();
        double newX = rec.getUpperLeft().getX() - Sizes.PADDLE_STEP;
        if (newX < 0) {
            // Wrap around to right
            newX = Sizes.X_SCREEN_SIZE - Sizes.PADDLE_WIDTH - Sizes.PADDLE_MARGIN;
        }
        rec.setUpperLeft(new Point(newX, Sizes.PADDLE_Y));
    }

    /**
     * move right, wrap to left if out of bounds.
     */
    public void moveRight() {
        Rectangle rec = this.getCollisionRectangle();
        double newX = rec.getUpperLeft().getX() + Sizes.PADDLE_STEP;
        if (newX + rec.getWidth() > Sizes.X_SCREEN_SIZE) {
            // Wrap around to left
            newX = Sizes.PADDLE_MARGIN;
        }
        rec.setUpperLeft(new Point(newX, Sizes.PADDLE_Y));
    }

    @Override
    public void timePassed() {
        if (keyboard.isPressed("a") || keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        } else if (keyboard.isPressed("d") || keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }

    @Override
    public void drawOn(DrawSurface d) {
        this.block.drawOn(d);
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return this.block.getCollisionRectangle();
    }

    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        Rectangle paddleRect = this.getCollisionRectangle();
        double regionWidth = paddleRect.getWidth() / 5;
        double hitX = collisionPoint.getX();
        double paddleStartX = paddleRect.getUpperLeft().getX();

        // determine which region was hit (1 to 5)
        int region = (int) ((hitX - paddleStartX) / regionWidth) + 1;

        // calculate the new velocity based on the region
        double speed = Math.sqrt(Math.pow(currentVelocity.getDx(), 2) + Math.pow(currentVelocity.getDy(), 2));
        double angle;

        switch (region) {
            case 1:
                angle = 300; // sharp left
                break;
            case 2:
                angle = 330; // slight left
                break;
            case 3:
                // invert vertical
                return new Velocity(currentVelocity.getDx(), -currentVelocity.getDy());
            case 4:
                angle = 30; // slight right
                break;
            case 5:
                angle = 60; // sharp right
                break;
            default:
                // Default behavior: invert vertical
                return new Velocity(currentVelocity.getDx(), -currentVelocity.getDy());
        }

        return Velocity.fromAngleAndSpeed(angle, speed);
    }


    /**
     * add object to game.
     *
     * @param g game.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}
