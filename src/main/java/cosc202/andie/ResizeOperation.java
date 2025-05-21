/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import static cosc202.andie.Andie.imagePanel;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.ResourceBundle;
import javax.swing.JOptionPane;

/**
 * A class that performs the operation of resizing an image
 *
 * @author kimda337
 */
public class ResizeOperation implements ImageOperation, Serializable {

    private double scale;
    private static BufferedImage original = null;
    private ResourceBundle bundle = ResourceBundle.getBundle("Bundle");
    /**
     * Creates a ResizeOperation object
     *
     * @param scale The scaling factor for resizing the image
     */
    public ResizeOperation(double scale) {
        this.scale = scale;
    }

     /**
     * Resizes the given image based on the scaling factor and returns the resized image.
     *
     *
     * @param input The original image to be resized
     * @return The resized image
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
        original = input;

        int newWidth = (int) (input.getWidth() * scale);
        int newHeight = (int) (input.getHeight() * scale);
        
           if (newWidth <= 0 || newHeight <= 0) {
                   EditableImage ed = imagePanel.getImage();
            ed.undo();
            JOptionPane.showMessageDialog(
                    null,
                    bundle.getString("Cannot Resize further or image size will be null"),
                    bundle.getString("Warning"),
                    JOptionPane.WARNING_MESSAGE);
     

            return null;
        }

        BufferedImage resized = new BufferedImage(newWidth, newHeight, input.getType());
        Graphics2D g = resized.createGraphics();

        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.drawImage(input, 0, 0, newWidth, newHeight, null);
        g.dispose();
        return resized;

    }

}
