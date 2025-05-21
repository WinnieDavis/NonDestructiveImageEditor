package cosc202.andie;

import cosc202.andie.MacroActions.FlipMacroAction;
import static cosc202.andie.ImageAction.target;
import cosc202.andie.MacroAction;
import cosc202.andie.MacroActions.ResizeMacroAction;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import java.util.ResourceBundle;

/**
 * <p>
 * Actions provided by the Edit menu.
 * </p>
 *
 * <p>
 * The Edit menu is very common across a wide range of applications. There are a
 * lot of operations that a user might expect to see here. In the sample code
 * there are Undo and Redo actions, but more may need to be added. .
 * </p>
 *
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 *
 * @author Steven Mills
 * @version 1.0
 */
public class EditActions {

    /**
     * A list of actions for the Edit menu.
     */
    protected ArrayList<Action> actions;
    private ResourceBundle bundle = ResourceBundle.getBundle("Bundle");

    /**
     * <p>
     * Create a set of Edit menu actions.
     * </p>
     */
    public EditActions() {
        actions = new ArrayList<>();

        Locale.setDefault(Locale.forLanguageTag(Andie.getLocale()));

        actions.add(new UndoAction(bundle.getString("Undo "), null, bundle.getString("Undo "), KeyEvent.VK_Z)); // ctrl z
        actions.add(new RedoAction(bundle.getString("Redo "), null, bundle.getString("Redo "), KeyEvent.VK_R)); // ctrl r

        actions.add(new ResizeAction(bundle.getString("Resize_50% "), 0.5, KeyEvent.VK_5)); // shift 5
        actions.add(new ResizeAction(bundle.getString("Resize_150% "), 1.5, KeyEvent.VK_1)); // shift 1
        actions.add(new FlipAction(bundle.getString("Flip_Horizontal "), true, KeyEvent.VK_LEFT)); // shift <-
        actions.add(new FlipAction(bundle.getString("Flip_Vertical "), false, KeyEvent.VK_UP)); // shift ->

        actions.add(new RotateAction(bundle.getString("Rotate_90 "), 90, KeyEvent.VK_9)); // shift 9
        actions.add(new RotateAction(bundle.getString("Rotate_180 "), 180, KeyEvent.VK_8)); //shift 8
        actions.add(new RotateAction(bundle.getString("Rotate_270 "), 270, KeyEvent.VK_7));//shift 7

        actions.add(new CropAction(bundle.getString("Crop"), KeyEvent.VK_K)); //ctrl K

        actions.add(new DrawAction(bundle.getString("Draw Rectangle"), "rectangle", KeyEvent.VK_R)); // shift r
        actions.add(new DrawAction(bundle.getString("Draw Oval"), "oval", KeyEvent.VK_O)); // shift O
        actions.add(new DrawAction(bundle.getString("Draw Line"), "line", KeyEvent.VK_L)); // shift L

        actions.add(new TextBoxAction(bundle.getString("Text Box"),KeyEvent.VK_T));

    }

    /**
     * <p>
     * Create a menu containing the list of Edit actions.
     * </p>
     *
     * @return The edit menu UI element.
     */
    public JMenu createMenu() {
        JMenu editMenu = new JMenu(bundle.getString("Edit"));
        Font customFont = new Font("SanSerif", Font.PLAIN, 14);
        editMenu.setForeground(Color.WHITE); // text col
        editMenu.setFont(customFont);

        for (Action action : actions) {
            JMenuItem menuItem = new JMenuItem(action);

            if (action instanceof FlipAction) {
                FlipAction flip = (FlipAction) action;
                if (flip.horizontal) {
                    menuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, KeyEvent.SHIFT_DOWN_MASK));
                } else {
                    menuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_UP, KeyEvent.SHIFT_DOWN_MASK));
                }

            } else if (action instanceof UndoAction || action instanceof RedoAction || action instanceof CropAction) {
                Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY);
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.CTRL_DOWN_MASK));
            } else {
                Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY);
                if (key != null && key != 0) {
                    menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.SHIFT_DOWN_MASK));
                }
            }

            editMenu.add(menuItem);
        }

        return editMenu;
    }

    /**
     * <p>
     * Action to undo an {@link ImageOperation}.
     * </p>
     *
     * @see EditableImage#undo()
     */
    public class UndoAction extends ImageAction {

        /**
         * <p>
         * Create a new undo action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        UndoAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the undo action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the UndoAction is triggered. It undoes
         * the most recently applied operation.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {

            try {
                target.getImage().undo();
                target.repaint();
                target.getParent().revalidate();
                Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        null,
                        bundle.getString("Hey, theres nothing more to undo!"),
                        bundle.getString("Error"),
                        JOptionPane.ERROR_MESSAGE
                );
            }

        }
    }

    /**
     * <p>
     * Action to redo an {@link ImageOperation}.
     * </p>
     *
     * @see EditableImage#redo()
     */
    public class RedoAction extends ImageAction {

        /**
         * <p>
         * Create a new redo action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        RedoAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the redo action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the RedoAction is triggered. It redoes
         * the most recently undone operation.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                target.getImage().redo();
                target.repaint();
                target.getParent().revalidate();
                Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        null,
                        bundle.getString("Hey, theres nothing more to redo!"),
                        bundle.getString("Error"),
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    /**
     * Action to resize an image
     */
    public class ResizeAction extends ImageAction {

        private double scale;

        /**
         * Create a new resize action
         *
         * @param name The name of the action
         * @param scale The scale factor to resize the image by
         */
        ResizeAction(String name, double scale, Integer mnemonic) {
            super(name, null, null, mnemonic);
            this.scale = scale;

        }

        /**
         * Callback for when the resize action is triggered
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            if (FileActions.getHasImage() == false) {
                JOptionPane.showMessageDialog(
                        null,
                        bundle.getString("Oops, no image has been opened. Please open an image and try again."),
                        bundle.getString("Error"),
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }
            //int newWidth =  *)
            target.getImage().resize(scale);
            target.repaint();
            target.getParent().revalidate();

            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new ResizeMacroAction(scale));
            }
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);

        }

    }

    /**
     * Action to rotate an image
     */
    public class RotateAction extends ImageAction {

        private int angle;

        /**
         * Create a new rotate action
         *
         * @param name The name of the action
         * @param angle The angle in degrees to rotate the image by
         */
        RotateAction(String name, int angle, Integer mnemonic) {
            super(name, null, "Rotate " + angle + "º", mnemonic);
            this.angle = angle;

        }

        /**
         * Callback for when the rotate action is triggered
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            if (FileActions.getHasImage() == false) {
                JOptionPane.showMessageDialog(
                        null,
                        bundle.getString("Oops, no image has been opened. Please open an image and try again."),
                        bundle.getString("Error"),
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }
            target.getImage().rotate(angle);
            target.repaint();
            target.getParent().revalidate();

            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new RotateMacroAction(angle));
            }
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }
    }

    /**
     * Action to flip an image
     */
    public class FlipAction extends ImageAction {

        private boolean horizontal;

        /**
         * Create a new flip action
         *
         * @param name The name of the action
         * @param horizontal If true, the image is flipped horizontally
         * otherwise, it is flipped vertically.
         */
        FlipAction(String name, boolean horizontal, Integer mnemonic) {
            super(name, null, name, mnemonic);
            this.horizontal = horizontal;
        }

        /**
         * Callback for when the flip action is triggered
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            if (FileActions.getHasImage() == false) {
                JOptionPane.showMessageDialog(
                        null,
                        bundle.getString("Oops, no image has been opened. Please open an image and try again."),
                        bundle.getString("Error"),
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }
            target.getImage().flip(horizontal);
            target.repaint();
            target.getParent().revalidate();
            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new FlipMacroAction(horizontal));
            }
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }
    }

    /**
     * Action to enable cropping mode in the image panel. When this is selected,
     * the user can drag to choose a region and crop it.
     */
    public class CropAction extends ImageAction {

        CropAction(String name, Integer mnemonic) {
            super(name, null, name, mnemonic);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (FileActions.getHasImage() == false) {
                JOptionPane.showMessageDialog(
                        null,
                        bundle.getString("Oops, no image has been opened. Please open an image and try again."),
                        bundle.getString("Error"),
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }
            if (ImageAction.getTarget() != null) {
                ImagePanel panel = (ImagePanel) ImageAction.getTarget();

                InputMap inputMap = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
                ActionMap actionMap = panel.getActionMap();

                inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "cancelCropMode");
                actionMap.put("cancelCropMode", new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        panel.cancelSelection();
                        panel.cancelCropMode();
                    }
                });

                panel.requestCropMode();
            }
            
        }
    }

    public class DrawAction extends ImageAction {

        private String shape;

        DrawAction(String name, String shape, Integer menomic) {
            super(name, null, name, menomic);
            this.shape = shape;

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (FileActions.getHasImage() == false) {
                JOptionPane.showMessageDialog(
                        null,
                        bundle.getString("Oops, no image has been opened. Please open an image and try again."),
                        bundle.getString("Error"),
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }
            ImagePanel panel = (ImagePanel) ImageAction.getTarget();

            Color chosen = JColorChooser.showDialog(null, bundle.getString("Choose colour"), Color.RED);
            if (chosen == null) {
                return;
            }

            InputMap im = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
            ActionMap am = panel.getActionMap();
            im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "cancelDrawMode");
            am.put("cancelDrawMode", new AbstractAction() {
                public void actionPerformed(ActionEvent e) {
                    panel.cancelSelection();
                    panel.cancelDrawMode();
                }
            });

            panel.requestDrawMode(shape, chosen);
        }
    }

    /**
     * Action to prepare text drawing on the image. After the user enters text
     * and chooses color and size, they can click on the image to place the
     * text.
     */
    public class TextBoxAction extends ImageAction {

        public TextBoxAction(String name, Integer menomic) {
            super(name, null, name, menomic);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
              if (FileActions.getHasImage() == false) {
                JOptionPane.showMessageDialog(
                        null,
                        bundle.getString("Oops, no image has been opened. Please open an image and try again."),
                        bundle.getString("Error"),
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }
            ImagePanel panel = (ImagePanel) ImageAction.getTarget();

            String inputText = JOptionPane.showInputDialog(bundle.getString("Enter text"));
            if (inputText == null || inputText.trim().isEmpty()) {
                return;
            }

            Color fontColor = JColorChooser.showDialog(null, bundle.getString("Choose text color"), Color.BLACK);
            if (fontColor == null) {
                fontColor = Color.BLACK;
            }

            Color boxColor = JColorChooser.showDialog(null, bundle.getString("Choose background color (optional)"), null);

            String sizeInput = JOptionPane.showInputDialog(bundle.getString("Enter font size"), "20");
            int fontSize = 20;
            try {
                fontSize = Integer.parseInt(sizeInput.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,bundle.getString("Invalid size"));
            }

            InputMap im = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
            ActionMap am = panel.getActionMap();
            im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "cancelTextDraw");
            am.put("cancelTextDraw", new AbstractAction() {
                public void actionPerformed(ActionEvent e) {
                    panel.cancelSelection();
                    panel.prepareTextDraw(null, null, null, 0);
                }
            });

            panel.prepareTextDraw(inputText, fontColor, boxColor, fontSize);
        }
    }
}
