import biuoop.DrawSurface;

/**
 * class for static balls.
 */
public class Ball implements Sprite {
    private Point center;
    private int radius;
    private java.awt.Color color;
    private Velocity velocity;
    private GameEnvironment gameEnvironment;
    /**
     * constructor for ball.
     *
     * @param center the center point
     * @param r      the radius
     * @param color  the color of ball
     * @param gameEnvironment game enviroment
     */
    public Ball(Point center, int r, java.awt.Color color, GameEnvironment gameEnvironment) {
        this.center = center;
        this.radius = r;
        this.color = color;
        this.velocity = null;
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * setter.
     * @param env env to be set.
     */
    public void setGameEnvironment(GameEnvironment env) {
        this.gameEnvironment = env;
    }
    /**
     * constructor for ball.
     *
     * @param center the center point
     * @param r      the radius
     * @param color  the color of ball
     */
    public Ball(Point center, int r, java.awt.Color color) {
        this.center = center;
        this.radius = r;
        this.color = color;
        this.velocity = null;
        this.gameEnvironment = new GameEnvironment();
    }
    /**
     * time passed.
     */
    public void timePassed() {
        moveOneStep();
    }

    /**
     * add to game.
     * @param g the game.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
    }

    /**
     * constructor for ball.
     *
     * @param x     x coordinate
     * @param y     y coordinate
     * @param r     the radius
     * @param color the color of ball
     * @param gameEnvironment game enviroment
     */
    public Ball(double x, double y, int r, java.awt.Color color, GameEnvironment gameEnvironment) {
        this.center = new Point(x, y);
        this.radius = r;
        this.color = color;
        this.velocity = null;
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * getter for x in middle point.
     *
     * @return returns the center x
     */
    public int getX() {
        return (int) this.center.getX();
    }

    /**
     * getter for y in middle point.
     *
     * @return returns the center y
     */
    public int getY() {
        return (int) this.center.getY();
    }

    /**
     * getter for radius.
     *
     * @return returns the radius
     */
    public int getSize() {
        return this.radius;
    }

    /**
     * getter for color.
     *
     * @return returns color
     */
    public java.awt.Color getColor() {
        return this.color;
    }

    /**
     * set Color.
     * @param c color to be set
     */
    public void setColor(java.awt.Color c) {
        this.color = c;
    }

    /**
     * remove ball from game.
     * @param g game.
     */
    public void removeFromGame(Game g) {
        g.removeSprite(this);
    }
    /**
     * method that draws the ball on a given surface.
     *
     * @param surface the surface in which we will draw
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle((int) this.getX(), (int) this.getY(), this.radius);
    }

    /**
     * setter method for velocity.
     *
     * @param v the velocity to be assigned
     */
    public void setVelocity(Velocity v) {
        this.velocity = v;
    }

    /**
     * setter method for velocity.
     *
     * @param dx dx to be assigned
     * @param dy dy to be assigned
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * getter method for velocity.
     *
     * @return the velocity
     */
    public Velocity getVelocity() {
        return this.velocity;
    }
    /**
     * Move the ball one step according to its velocity.
     * Handle collisions with game objects.
     */
    public void moveOneStep() {
        if (this.velocity == null) {
            return; // no movement if no velocity
        }

        // check for collision before moving
        Point nextCenter = this.velocity.applyToPoint(this.center);
        Line trajectory = new Line(this.center, nextCenter);
        CollisionInfo collisionInfo = this.gameEnvironment.getClosestCollision(trajectory);

        if (collisionInfo == null) {
            // no collision, move normally
            this.center = nextCenter;
        } else {
            // collision detected
            Collidable collisionObject = collisionInfo.collisionObject();
            Point collisionPoint = collisionInfo.collisionPoint();
            Rectangle collisionRect = collisionObject.getCollisionRectangle();

            // determine if this is a paddle by examining its properties rather than its type
            double paddleTop = collisionRect.getUpperLeft().getY();
            double paddleBottom = paddleTop + collisionRect.getHeight();
            boolean isWiderThanTall = collisionRect.getWidth() > collisionRect.getHeight();
            boolean isInLowerPart = paddleTop > 400; // Assuming game height around 600
            boolean isPaddleLike = isWiderThanTall && isInLowerPart;

            if (isPaddleLike) {
                // handle padle collsision - check if collision is with the top of the paddle
                if (this.center.getY() + this.radius >= paddleTop - 1 && this.velocity.getDy() > 0) {
                    // move ball to just above the paddle with a small gap
                    this.center = new Point(this.center.getX(), paddleTop - this.radius - 1);
                    // ball is moving upward
                    this.velocity = collisionObject.hit(this, collisionPoint, this.velocity);
                    return; // Skip normal collision response
                }
                // check if collision is with the bottom of the paddle
                if (this.center.getY() - this.radius <= paddleBottom + 1 && this.velocity.getDy() < 0) {
                    // move ball to just below the paddle with a small gap
                    this.center = new Point(this.center.getX(), paddleBottom + this.radius + 1);
                    // ensure ball is moving downward
                    this.velocity = new Velocity(this.velocity.getDx(), Math.abs(this.velocity.getDy()));
                    return; // Skip normal collision response
                }
            }
            // normal collision response for non-paddle objects or paddle sides
            this.velocity = collisionObject.hit(this, collisionPoint, this.velocity);
        }
    }
    /**
     * upgraded version in which we check for any begin and end the moving.
     * @param begin the begining point
     * @param end end point
     */
    public void moveOneStepInArea(Point begin, Point end) {
        checkInSquareArea(begin, end);
        this.center = this.getVelocity().applyToPoint(this.center);

    }
    /**
     * checks if the ball is inside a specified area (square) and updated as needed the dx,dy.
     * @param begin begin point
     * @param end end point of square
     * */
    private void checkInSquareArea(Point begin, Point end) {
        if (this.getY() + this.radius >= end.getY() || this.getY() - this.radius <= begin.getY()) {
            this.setVelocity(this.getVelocity().getDx(), -this.getVelocity().getDy());
        }
        if (this.getX() + this.radius >= end.getX() || this.getX() - this.radius <= begin.getX()) {
            this.setVelocity(-this.getVelocity().getDx(), this.getVelocity().getDy());
        }
    }

}