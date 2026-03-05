import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import java.awt.Color;

/**
 * game class.
 */
public class Game {
    private SpriteCollection sprites;
    private GameEnvironment environment;
    private GUI gui;
    private Counter blockCounter;
    private Counter ballCounter;
    private Counter score;
    /**
     * Empty constructor.
     */
    public Game() {
        sprites = new SpriteCollection();
        environment = new GameEnvironment();
        blockCounter = new Counter();
        ballCounter = new Counter();
        score = new Counter();
        gui = new GUI("arkanoid", Sizes.X_SCREEN_SIZE, Sizes.Y_SCREEN_SIZE);
    }

    /**
     * open construcotr.
     *
     * @param sprites     sprites
     * @param environment enviroment
     */
    public Game(SpriteCollection sprites, GameEnvironment environment) {
        this.sprites = sprites;
        this.environment = environment;
    }

    /**
     * Remove collidable.
     * @param c collidable to remove
     */
    public void removeCollidable(Collidable c) {
        environment.removeCollidable(c);
    }
    /**
     * remove a sprite from the sprite collection.
     * @param s sprite to be removed
     */
    public void removeSprite(Sprite s) {
    sprites.removeSprite(s);
    }



    /**
     * add collidable to list.
     *
     * @param c the collidable to be added.
     */
    public void addCollidable(Collidable c) {
        environment.addCollidable(c);
    }

    /**
     * add a sprite.
     * @param s the sprite to be added.
     */
    public void addSprite(Sprite s) {
        sprites.addSprite(s);
    }

    /**
     * // Initialize a new game: create the Blocks and Ball (and Paddle)
     * // and add them to the game.
     */
    public void initialize() {
        Ball ball1 = new Ball(new Point(400, 300), Sizes.BALL_RADIUS, Color.RED);
        ball1.setVelocity(-4, -4);
        ball1.addToGame(this);
        Ball ball2 = new Ball(new Point(500, 300), Sizes.BALL_RADIUS, Color.RED);
        ball2.setVelocity(4, -4);
        ball2.addToGame(this);
        ballCounter.increase(2);
        BallRemover ballRemover = new BallRemover(this, ballCounter);

        int blockWidth = Sizes.BLOCK_WIDTH;
        int blockHeight = Sizes.BLOCK_HEIGHT;
        int screenWidth = Sizes.X_SCREEN_SIZE;
        int startY = 50;
        Color[] colors = {Color.MAGENTA, Color.PINK, Color.RED, Color.BLUE, Color.GREEN, Color.CYAN};
        int[] blocksPerRow = {12, 10, 8, 6, 4, 2};

        BlockRemover remover = new BlockRemover(this, blockCounter);
        ScoreTrackingListener scoreTracker = new ScoreTrackingListener(score);
        for (int row = 0; row < blocksPerRow.length; row++) {
            int blocksInRow = blocksPerRow[row];
            int totalWidth = blocksInRow * blockWidth;
            int startX = (screenWidth - totalWidth) / 2;
            for (int i = 0; i < blocksInRow; i++) {
                int x = startX + i * blockWidth;
                int y = startY + row * blockHeight;
                Rectangle rect = new Rectangle(new Point(x, y), blockWidth, blockHeight);
                Block block = new Block(rect);
                rect.setColor(colors[row]);
                block.addToGame(this);
                block.addHitListener(remover);
                block.addHitListener(scoreTracker);
                blockCounter.increase(1);
            }
        }

        Block left = new Block(new Rectangle(new Point(0, 0), Sizes.BORDER_THICKNESS, Sizes.Y_SCREEN_SIZE));
        left.addToGame(this);
        Block right = new Block(new Rectangle(new Point(Sizes.X_SCREEN_SIZE - Sizes.BORDER_THICKNESS, 0),
                Sizes.BORDER_THICKNESS, Sizes.Y_SCREEN_SIZE));
        right.addToGame(this);
        Block top = new Block(new Rectangle(new Point(0, 0), Sizes.X_SCREEN_SIZE, Sizes.BORDER_THICKNESS));
        top.addToGame(this);
        Block bottom = new Block(new Rectangle(new Point(0, Sizes.Y_SCREEN_SIZE - Sizes.BORDER_THICKNESS),
                Sizes.X_SCREEN_SIZE, Sizes.BORDER_THICKNESS));
        bottom.addToGame(this);
        bottom.addHitListener(ballRemover);

        ScoreIndicator scoreIndicator = new ScoreIndicator(score, Sizes.X_SCREEN_SIZE / 2,
                Sizes.BORDER_THICKNESS - 5);
        this.addSprite(scoreIndicator);
        int paddleX = (Sizes.X_SCREEN_SIZE - Sizes.PADDLE_WIDTH) / 2;
        Rectangle paddleRect = new Rectangle(new Point(paddleX, Sizes.PADDLE_Y), Sizes.PADDLE_WIDTH,
                Sizes.PADDLE_HEIGHT);
        Paddle paddle = new Paddle(new Block(paddleRect), gui.getKeyboardSensor());
        paddle.addToGame(this);

        ball1.setGameEnvironment(environment);
        ball2.setGameEnvironment(environment);
    }


    // Run the game -- start the animation loop.

    /**
     * method that runs the code.
     */
    public void run() {
        Sleeper sleeper = new Sleeper();
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;
        while (true) {
            if (this.blockCounter.getValue() == 0) {
                score.increase(100);
                System.out.println("You win!\nYour score is: " + score.getValue());
                System.exit(1);
            } else if (this.ballCounter.getValue() == 0) {
                System.out.println("Game over!\nYour score is: " + score.getValue());
                System.exit(1);
            }
            long startTime = System.currentTimeMillis(); // timing
            DrawSurface d = gui.getDrawSurface();
            this.sprites.drawAllOn(d);
            gui.show(d);
            this.sprites.notifyAllTimePassed();
            // timing
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }
    }
}


