package cosc202.andie;


import java.awt.image.BufferedImage;
import java.io.Serializable;

public interface MacroAction extends Serializable {
    BufferedImage apply(BufferedImage input);
}
