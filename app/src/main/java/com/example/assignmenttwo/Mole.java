package com.example.assignmenttwo;

import android.widget.ImageView;

/**
 * One hole on the 3x3 game board.
 *
 * <p>A mole knows its position, the ImageView that draws the hole and whether a mole is
 * currently showing in it. GameLogic is the only class that changes the visibility.</p>
 */
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    /** Position of this hole in the grid, 0 to 8. */
    public int getIndex() {
        return index;
    }

    /** The ImageView that displays the hole. */
    public ImageView getImageView() {
        return imageView;
    }

    /** True while a mole is showing in this hole. */
    public boolean isVisible() {
        return isVisible;
    }

    /** Records whether a mole is showing in this hole. */
    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }
}
