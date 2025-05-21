package cosc202.andie;//..

import java.awt.Color;
import java.awt.Font;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * .
 * <p>
 * Actions provided by the View menu.
 * </p>
 *
 * <p>
 * The View menu contains actions that affect how the image is displayed in the
 * application. These actions do not affect the contents of the image itself,
 * just the way it is displayed.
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
public class ViewActions {

    /**
     * A list of actions for the View menu.
     */
    protected ArrayList<Action> actions;
      private ResourceBundle bundle = ResourceBundle.getBundle("Bundle");

    /**
     * <p>
     * Create a set of View menu actions.
     * </p>
     */
    public ViewActions() {
        Locale.setDefault(Locale.forLanguageTag(Andie.getLocale()));
        
        actions = new ArrayList<>();
        actions.add(new ZoomInAction(bundle.getString("Zoom In"), null, bundle.getString("Zoom In"), KeyEvent.VK_PLUS)); // no VK +/- exists for KeyEvent package
        actions.add(new ZoomOutAction(bundle.getString("Zoom Out"), null, bundle.getString("Zoom Out"), KeyEvent.VK_MINUS));
        actions.add(new ZoomFullAction(bundle.getString("Zoom Fill Screen"), null, bundle.getString("Zoom Full"), KeyEvent.VK_Z));
    }

    /**
     * <p>
     * Create a menu containing the list of View actions.
     * </p>
     *
     * @return The view menu UI element.
     */
    public JMenu createMenu() {
        JMenu viewMenu = new JMenu(bundle.getString("View"));
         Font customFont = new Font("SanSerif", Font.PLAIN, 14);
        viewMenu.setForeground(Color.WHITE); // text col
        viewMenu.setFont(customFont);

        for (Action action : actions) {
            JMenuItem menuItem = new JMenuItem(action);
            Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY); //getting the value of the key setup above
            if (key != null && key != 0) {  // Only if a valid key is set
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.SHIFT_DOWN_MASK));//
            }
            viewMenu.add(menuItem);
        }

        return viewMenu;
    }

    /**
     * <p>
     * Action to zoom in on an image.
     * </p>
     *
     * <p>
     * Note that this action only affects the way the image is displayed, not
     * its actual contents.
     * </p>
     */
    public class ZoomInAction extends ImageAction {

        /**
         * <p>
         * Create a new zoom-in action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        ZoomInAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the zoom-in action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the ZoomInAction is triggered. It
         * increases the zoom level by 10%, to a maximum of 200%.
         * </p>
         *
         * @param e The event triggering this callback.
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
            target.setZoomNoLimitations(target.getZoom() + 10);
            target.repaint();
            target.getParent().revalidate();
        }

    }

    /**
     * <p>
     * Action to zoom out of an image.
     * </p>
     *
     * <p>
     * Note that this action only affects the way the image is displayed, not
     * its actual contents.
     * </p>
     */
    public class ZoomOutAction extends ImageAction {

        /**
         * <p>
         * Create a new zoom-out action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        ZoomOutAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the zoom-out action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the ZoomOutAction is triggered. It
         * decreases the zoom level by 10%, to a minimum of 50%.
         * </p>
         *
         * @param e The event triggering this callback.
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
            target.setZoomNoLimitations(target.getZoom() - 10);
            target.repaint();
            target.getParent().revalidate();
        }

    }

    /**
     * <p>
     * Action to reset the zoom level to actual size.
     * </p>
     *
     * <p>
     * Note that this action only affects the way the image is displayed, not
     * its actual contents.
     * </p>
     */
    public class ZoomFullAction extends ImageAction {

        /**
         * <p>
         * Create a new zoom-full action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        ZoomFullAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the zoom-full action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the ZoomFullAction is triggered. It
         * resets the Zoom level to 100%.
         * </p>
         *
         * @param e The event triggering this callback.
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
            target.setDimensions(target.getParent().getSize());//my line
            target.repaint();
            target.getParent().revalidate();
        }

    }

}
