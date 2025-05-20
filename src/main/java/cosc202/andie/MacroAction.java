package cosc202.andie;

import java.awt.image.BufferedImage;
import java.io.Serializable;

/**
 * An interface for actions that can be saved as a macro
 */
public interface MacroAction extends Serializable {

    /**
     * Applies macro action to the input image
     *
     * @param input the image to process
     * @return the result image
     */
    BufferedImage apply(BufferedImage input);
}

