import biuoop.DrawSurface;

import java.util.ArrayList;
import java.util.List;

/**
 * Sprite collection.
 */
public class SpriteCollection {

    private List<Sprite> sprites;

    /**
     * Constructor.
     */
    public SpriteCollection() {
        this.sprites = new ArrayList<Sprite>();
    }

    /**
     * Add sprite to coll.
     * @param s the to be added
     */
    public void addSprite(Sprite s) {
        sprites.add(s);
    }
    // call timePassed() on all sprites.


    /**
     * remove sprite from list.
     * @param s the to be removed
     */
    public void removeSprite(Sprite s) {
        sprites.remove(s);
    }
    /**
     *     // call timePassed() on all sprites.
     */
    public void notifyAllTimePassed() {
        List<Sprite> spritesCopy = new ArrayList<>(this.sprites);
        for (Sprite s : spritesCopy) {
            s.timePassed();
        }
    }

    /**
     * Draw sprites.
     * @param d drawsurface.
     */
    // call drawOn(d) on all sprites.
    public void drawAllOn(DrawSurface d) {
        for (int i = 0; i < sprites.size(); i++) {
            sprites.get(i).drawOn(d);
        }
    }
}

