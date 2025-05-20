package cosc202.andie;


import java.awt.image.BufferedImage;
import java.io.Serializable;

public interface MacroAction extends ImageOperation, Serializable {
    BufferedImage apply(BufferedImage input);
}

