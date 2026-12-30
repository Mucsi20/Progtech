package Model;

/**
 * Base abstraction for map items that Yogi can collect once.
 */
public abstract class Collectible extends Sprite {
    private boolean gathered = false;

    /**
     * Creates an uncollected item at the specified position with the given dimensions.
     *
     * @param position top-left coordinates in pixels
     * @param size     width and height in pixels
     */
    protected Collectible(Position position, Size size) {
        super(position, size);
    }

    /**
     * Returns whether this item has already been collected.
     *
     * @return {@code true} if the item has been gathered, {@code false} otherwise
     */
    public boolean isGathered() {
        return gathered;
    }

    /**
     * Marks this item as gathered.
     */
    void gather() {
        gathered = true;
    }
}