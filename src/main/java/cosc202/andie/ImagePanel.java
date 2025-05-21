package cosc202.andie;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import cosc202.andie.DrawOperations.*;
import static cosc202.andie.ImageAction.target;
import cosc202.andie.MacroActions.DrawMacroAction;

/**
 * <p>
 * UI display element for {@link EditableImage}s. .
 * </p>
 * .
 * <p>
 * This class extends {@link JPanel} to allow for rendering of an image, as well
 * . as zooming in and out.
 * </p>
 * .
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 *
 * @author Steven Mills
 * @version 1.0
 */
public class ImagePanel extends JPanel implements MouseWheelListener, MouseListener, MouseMotionListener {

    /**
     * The image to display in the ImagePanel.
     */
    private EditableImage image;
    public boolean isShowingOriginal = false;

    /**
     * <p>
     * The zoom-level of the current view. A scale of 1.0 represents actual
     * size; 0.5 is zoomed out to half size; 1.5 is zoomed in to one-and-a-half
     * size; and so forth.
     * </p>
     *
     * <p>
     * Note that the scale is internally represented as a multiplier, but
     * externally as a percentage.
     * </p>
     */
    private double scale;

    private Point selectionStart = null;
    private Point selectionEnd = null;
    private boolean selecting = false;
    private boolean cropOnSelection = false;
    private Color drawColor = Color.RED;
    private String pendingText = null;
    private Color textColor = Color.BLACK;
    private Color textBoxColor = null;
    private int textSize = 20;

    /**
     * <p>
     * Create a new ImagePanel.
     * </p>
     *
     * <p>
     * Newly created ImagePanels have a default zoom level of 100%
     * </p>
     */
    public ImagePanel() {
        image = new EditableImage();
        scale = 1.0;
        addMouseWheelListener(this);
        addMouseListener(this);
        addMouseMotionListener(this);

        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_K, InputEvent.CTRL_DOWN_MASK), "cropImage");
        getActionMap().put("cropImage", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                cropToSelectedRegion();
            }
        });
    }

    /**
     * <p>
     * Get the currently displayed image
     * </p>
     *
     * @return the image currently displayed.
     */
    @SuppressWarnings("NonPublicExported")
    public EditableImage getImage() {
        return image;
    }

    /**
     * <p>
     * Get the current zoom level as a percentage.
     * </p>
     *
     * <p>
     * The percentage zoom is used for the external interface, where 100% is the
     * original size, 50% is half-size, etc.
     * </p>
     *
     * @return The current zoom level as a percentage.
     */
    public double getZoom() {
        return 100 * scale;
    }

    public Dimension getDimensions() {
        int width = image.getCurrentImage().getWidth();
        int height = image.getCurrentImage().getHeight();
        Dimension imageDimensions = new Dimension(width, height);
        return imageDimensions;
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        int amountMoved = e.getWheelRotation();
        if (e.isControlDown()) {
            if (amountMoved > 0) {
                double currentZoom = this.getZoom();
                this.setZoomNoLimitations(currentZoom + 10);
            } else if (amountMoved < 0) {
                double currentZoom = this.getZoom();
                this.setZoomNoLimitations(currentZoom - 10);

            }

            this.getPreferredSize();
            this.revalidate();
            this.repaint();
        }
    }

    /**
     * <p>
     * Set the current zoom level as a percentage.
     * </p>
     *
     * <p>
     * The percentage zoom is used for the external interface, where 100% is the
     * original size, 50% is half-size, etc. The zoom level is restricted to the
     * range [50, 200].
     * </p>
     *
     * @param zoomPercent The new zoom level as a percentage.
     */
    public void setZoom(double zoomPercent) {
        if (zoomPercent < 0) {
            zoomPercent = 0;
        }
        if (zoomPercent > 200) {
            zoomPercent = 200;
        }
        scale = zoomPercent / 100;
        // System.out.println(zoomPercent);
    }

    public void setZoomNoLimitations(double zoomPercent) {
        if (zoomPercent < 1) {
            zoomPercent = 1;
        }
        if (zoomPercent > 3000) {
            zoomPercent = 3000;
        }
        scale = zoomPercent / 100;
        //System.out.println(zoomPercent);
    }

    /**
     * <p>
     * Gets the preferred size of this component for UI layout.
     * </p>
     *
     * <p>
     * The preferred size is the size of the image (scaled by zoom level), or a
     * default size if no image is present.
     * </p>
     *
     * @return The preferred size of this component.
     */
    @Override
    public Dimension getPreferredSize() {
        if (image.hasImage()) {
            return new Dimension((int) Math.round(image.getCurrentImage().getWidth() * scale),
                    (int) Math.round(image.getCurrentImage().getHeight() * scale));
        } else {
            return new Dimension(450, 450);
        }
    }

    public void setDimensions(Dimension panelSize) {

        BufferedImage originalImage = image.getCurrentImage();

        if (originalImage != null && originalImage.getWidth() > 0 && originalImage.getHeight() > 0) {
            int imageWidth = originalImage.getWidth();
            int imageHeight = originalImage.getHeight();
            int panelWidth = panelSize.width;
            int panelHeight = panelSize.height;

            double scaleWidth = (double) panelWidth / imageWidth;
            double scaleHeight = (double) panelHeight / imageHeight;

            // scales by the smallest one
            double scaleFactor = Math.min(scaleWidth, scaleHeight);

            // Convert to zoom percentage
            setZoomNoLimitations(scaleFactor * 100);

            revalidate();
            repaint();

        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (image.hasImage()) {
            selectionStart = e.getPoint();
            selectionEnd = e.getPoint();
            selecting = true;
            repaint();
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (selecting) {
            selectionEnd = e.getPoint();
            selecting = false;
            repaint();
            if (cropOnSelection) {
                cropToSelectedRegion();
                cropOnSelection = false;
            }
        }
        if (drawOnSelection && selectionStart != null && selectionEnd != null) {
            Point start = imagePoint(selectionStart);
            Point end = imagePoint(selectionEnd);

            switch (drawShape) {
                case "rectangle": {
                    int x = Math.min(start.x, end.x);
                    int y = Math.min(start.y, end.y);
                    int w = Math.abs(start.x - end.x);
                    int h = Math.abs(start.y - end.y);
                    image.apply(new DrawRectangleOperation(new Rectangle(x, y, w, h), drawColor));
                    if (Andie.isRecording && Andie.currentMacro != null) {
                        Andie.currentMacro.addAction(new DrawMacroAction(drawShape, x, y, w, h, drawColor, null, null, null, null, null));
                    }
                    Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);

                    break;

                }
                case "oval": {
                    int x = Math.min(start.x, end.x);
                    int y = Math.min(start.y, end.y);
                    int w = Math.abs(start.x - end.x);
                    int h = Math.abs(start.y - end.y);
                    image.apply(new DrawOvalOperation(new Rectangle(x, y, w, h), drawColor));
                    if (Andie.isRecording && Andie.currentMacro != null) {
                        Andie.currentMacro.addAction(new DrawMacroAction(drawShape, x, y, w, h, drawColor, null, null, null, null, null));
                    }
                    break;
                }
                case "line": {
                    image.apply(new DrawLineOperation(start, end, drawColor));
                    if (Andie.isRecording && Andie.currentMacro != null) {
                        Andie.currentMacro.addAction(new DrawMacroAction(drawShape, null, null, null, null, drawColor, start, end, null, null, null));
                    }
                    break;
                }
            }
            cancelSelection();
            cancelDrawMode();
            repaint();
        }
        if (pendingText != null && textColor != null && textSize > 0) {
            int panelWidth = this.getWidth();
            int panelHeight = this.getHeight();
            int imgWidth = (int) (image.getCurrentImage().getWidth() * scale);
            int imgHeight = (int) (image.getCurrentImage().getHeight() * scale);
            int offsetX = (panelWidth - imgWidth) / 2;
            int offsetY = (panelHeight - imgHeight) / 2;

            int imageX = (int) ((e.getX() - offsetX) / scale);
            int imageY = (int) ((e.getY() - offsetY) / scale);

            image.apply(new TextBoxOperation(pendingText, imageX, imageY, textColor, textBoxColor, textSize));

            repaint();
            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new DrawMacroAction(drawShape, imageX, imageY, null, null, textColor, null, null, textBoxColor, textSize, pendingText));
            }
            pendingText = null;
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // if (selecting) {
        //     cancelSelection();
        // }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (selecting) {
            selectionEnd = e.getPoint();
            repaint();
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }

    public void cancelSelection() {
        selectionStart = null;
        selectionEnd = null;
        selecting = false;
        repaint();
    }

    public Rectangle getSelectedRegion() {
        if (selectionStart != null && selectionEnd != null) {
            int x = Math.min(selectionStart.x, selectionEnd.x);
            int y = Math.min(selectionStart.y, selectionEnd.y);
            int width = Math.abs(selectionStart.x - selectionEnd.x);
            int height = Math.abs(selectionStart.y - selectionEnd.y);

            // int panelWidth = getWidth();
            // int panelHeight = getHeight();
            // int imgOriginalWidth = image.getCurrentImage().getWidth();
            // int imgOriginalHeight = image.getCurrentImage().getHeight();
            // int imgDisplayWidth = (int) Math.round(imgOriginalWidth * scale);
            // int imgDisplayHeight = (int) Math.round(imgOriginalHeight * scale);
            // int offsetX = (panelWidth - imgDisplayWidth) / 2;
            // int offsetY = (panelHeight - imgDisplayHeight) / 2;
            //
            // int imageX = (int) Math.round((x - offsetX) / scale);
            // int imageY = (int) Math.round((y - offsetY) / scale);
            // int imageWidth = (int) Math.round(width / scale);
            // int imageHeight = (int) Math.round(height / scale);
            // imageX = Math.max(0, Math.min(imageX, imgOriginalWidth - 1));
            // imageY = Math.max(0, Math.min(imageY, imgOriginalHeight - 1));
            // imageWidth = Math.min(imageWidth, imgOriginalWidth - imageX);
            // imageHeight = Math.min(imageHeight, imgOriginalHeight - imageY);
            // return new Rectangle(imageX, imageY, imageWidth, imageHeight);
            return new Rectangle(x, y, width, height);
        }
        return null;
    }

    public void cropToSelectedRegion() {
        if (image.hasImage()) {
            Rectangle region = getSelectedRegion();
            if (region != null && region.width > 0 && region.height > 0) {
                BufferedImage current = image.getCurrentImage();

                int panelWidth = this.getWidth();
                int panelHeight = this.getHeight();
                int imgWidth = (int) (current.getWidth() * scale);
                int imgHeight = (int) (current.getHeight() * scale);
                int offsetX = (panelWidth - imgWidth) / 2;
                int offsetY = (panelHeight - imgHeight) / 2;

                int imageX = (int) ((region.x - offsetX) / scale);
                int imageY = (int) ((region.y - offsetY) / scale);
                int imageWidth = (int) (region.width / scale);
                int imageHeight = (int) (region.height / scale);

                imageX = Math.max(0, Math.min(imageX, current.getWidth() - 1));
                imageY = Math.max(0, Math.min(imageY, current.getHeight() - 1));
                imageWidth = Math.min(imageWidth, current.getWidth() - imageX);
                imageHeight = Math.min(imageHeight, current.getHeight() - imageY);

                BufferedImage cropped = current.getSubimage(imageX, imageY, imageWidth, imageHeight);
                image.apply(new CropOperation(imageX, imageY, imageWidth, imageHeight));
                target.setDimensions(target.getParent().getSize());
                Integer widthAfterResize = target.getWidth();
                Integer heightAfterResize = target.getHeight();
                cancelSelection();
                revalidate();
                repaint();
                if (Andie.isRecording && Andie.currentMacro != null) {
                    Andie.currentMacro.addAction(new CropMacroAction(imageX, imageY, imageWidth, imageHeight));
                }
                Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);

            }
        }
    }

    public void requestCropMode() {
        cropOnSelection = true;
    }

    public void cancelCropMode() {
        cropOnSelection = false;
    }

//    public enum DrawMode{
//    NONE, RECTANGLE, OVAL, LINE
//    }
//    private DrawMode drawMode = DrawMode.NONE;
//    public void requestDrawMode(DrawMode mode){
//    this.drawMode = mode;
//    }
    private boolean drawOnSelection = false;
    private String drawShape = null;

    public void requestDrawMode(String shape, Color color) {
        drawOnSelection = true;
        drawShape = shape;
        drawColor = color;
    }

    public void cancelDrawMode() {
        drawOnSelection = false;
        drawShape = null;
    }

    private int imageX(int screenX) {
        int panelWidth = getWidth();
        int imgWidth = (int) (image.getCurrentImage().getWidth() * scale);
        int offsetX = (panelWidth - imgWidth) / 2;
        return (int) ((screenX - offsetX) / scale);
    }

    private int imageY(int screenY) {
        int panelHeight = getHeight();
        int imgHeight = (int) (image.getCurrentImage().getHeight() * scale);
        int offsetY = (panelHeight - imgHeight) / 2;
        return (int) ((screenY - offsetY) / scale);
    }

    private Point imagePoint(Point screen) {
        return new Point(imageX(screen.x), imageY(screen.y));
    }

    public void prepareTextDraw(String text, Color fontColor, Color backgroundColor, int size) {
        this.pendingText = text;
        this.textColor = fontColor;
        this.textBoxColor = backgroundColor;
        this.textSize = size;
    }

    /**
     * <p>
     * (Re)draw the component in the GUI.
     * </p>
     *
     * @param g The Graphics component to draw the image on.
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (image.hasImage()) {
            Graphics2D g2 = (Graphics2D) g.create();
            int panelWidth = this.getWidth();
            int panelHeight = this.getHeight();
            int imgWidth = (int) (image.getCurrentImage().getWidth() * scale);
            int imgHeight = (int) (image.getCurrentImage().getHeight() * scale);
            //g2.translate(widthOfPanel/4, heightOfPanel/4);
            int x = (panelWidth - imgWidth) / 2;
            int y = (panelHeight - imgHeight) / 2;

            g2.scale(scale, scale);

            BufferedImage imgToDraw = isShowingOriginal ? image.getOriginalImage() : image.getCurrentImage();
            g2.drawImage(imgToDraw, null, (int) (x / scale), (int) (y / scale));

            if (selecting && selectionStart != null && selectionEnd != null) {
                Graphics2D g2Selection = (Graphics2D) g.create();
                g2Selection.setColor(Color.BLACK);
                g2Selection.setStroke(new BasicStroke(1));

                if ("line".equalsIgnoreCase(drawShape)) {
                    g2Selection.drawLine(
                            selectionStart.x,
                            selectionStart.y,
                            selectionEnd.x,
                            selectionEnd.y
                    );
                } else if ("oval".equalsIgnoreCase(drawShape)) {
                    int ovalX = Math.min(selectionStart.x, selectionEnd.x);
                    int ovalY = Math.min(selectionStart.y, selectionEnd.y);
                    int ovalWidth = Math.abs(selectionStart.x - selectionEnd.x);
                    int ovalHeight = Math.abs(selectionStart.y - selectionEnd.y);
                    g2Selection.drawOval(ovalX, ovalY, ovalWidth, ovalHeight);
                } else {
                    int rectX = Math.min(selectionStart.x, selectionEnd.x);
                    int rectY = Math.min(selectionStart.y, selectionEnd.y);
                    int rectWidth = Math.abs(selectionStart.x - selectionEnd.x);
                    int rectHeight = Math.abs(selectionStart.y - selectionEnd.y);
                    g2Selection.drawRect(rectX, rectY, rectWidth, rectHeight);
                }
            }
            g2.dispose();
        }
    }
}
