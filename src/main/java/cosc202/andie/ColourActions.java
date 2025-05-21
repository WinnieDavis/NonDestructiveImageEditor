package cosc202.andie;

import cosc202.andie.MacroActions.BrightnessAndContrastMacroAction;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.ChangeListener;
import java.util.ResourceBundle;

/**
 * <p>
 * Actions provided by the Colour menu.
 * </p>
 *
 * <p>
 * The Colour menu contains actions that affect the colour of each pixel .
 * directly without reference to the rest of the image. This includes conversion
 * to greyscale in the sample code, but more operations will need to be added.
 * </p>
 *
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 *
 * @author Group A
 * @version 1.0
 */
public class ColourActions {

    /**
     * A list of actions for the Colour menu.
     */
    protected ArrayList<Action> actions;
    protected ArrayList<Action> colorActions;
    private ResourceBundle bundle = ResourceBundle.getBundle("Bundle");

    /**
     * <p>
     * Create a set of Colour menu actions.
     * </p>
     */
    public ColourActions() {
        // The following are all Shift keyshortcuts
        Locale.setDefault(Locale.forLanguageTag(Andie.getLocale()));
        actions = new ArrayList<>();
        actions.add(new ConvertToGreyAction(bundle.getString("Greyscale"), null, bundle.getString("Convert to greyscale"), KeyEvent.VK_G));
        //actions.add(new ColourChanelCyclingAction("ColourChanelCycilng", null, "Colour Chanel Cycle", KeyEvent.VK_D));

        colorActions = new ArrayList<>();
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("RGB"), null, bundle.getString("RGB"), KeyEvent.VK_1));
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("GBR"), null, bundle.getString("GBR"), KeyEvent.VK_2));
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("BRG"), null, bundle.getString("BRG"), KeyEvent.VK_3));// this one change to
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("RBG"), null, bundle.getString("RBG"), KeyEvent.VK_4));
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("GRB"), null, bundle.getString("GRB"), KeyEvent.VK_5));
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("BGR"), null, bundle.getString("BGR"), KeyEvent.VK_6));
        //Color Inversion Action
        actions.add(new ColourInversionAction(bundle.getString("Invert Colors"), null, bundle.getString("Invert the colors of the image"), KeyEvent.VK_I));
        //Brightness and Contrast Action
        actions.add(new BrightnessAndContrastAction(bundle.getString("Brightness and Contrast"), null, bundle.getString("Adjust Brightness and Contrast"), KeyEvent.VK_C));
    }

    /**
     * <p>
     * Create a menu containing the list of Colour actions.
     * </p>
     *
     * @return The colour menu UI element.
     */
    public JMenu createMenu() {
        JMenu fileMenu = new JMenu(bundle.getString("Colour Actions"));
        Font customFont = new Font("SanSerif", Font.PLAIN, 14);
        fileMenu.setForeground(Color.WHITE); // text col
        fileMenu.setFont(customFont);

        for (Action action : actions) {
            JMenuItem menuItem = new JMenuItem(action);
            Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY); //getting the value of the key setup above
            if (key != null && key != 0) {  // Only if a valid key is set
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.SHIFT_DOWN_MASK));//
            }
            fileMenu.add(menuItem);
        }

        JMenu colourCycleMenu = new JMenu(bundle.getString("Colour Chanel Cycling"));
        for (Action action : colorActions) {
            JMenuItem menuItem = new JMenuItem(action);
            Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY); //getting the value of the key setup above
            if (key != null && key != 0) {  // Only if a valid key is set
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.SHIFT_DOWN_MASK));//
            }
            colourCycleMenu.add(menuItem);
        }
        fileMenu.add(colourCycleMenu);

        return fileMenu;
    }

    /**
     * <p>
     * Action to convert an image to greyscale.
     * </p>
     *
     * @see ConvertToGrey
     */
    public class ConvertToGreyAction extends ImageAction {

        /**
         * <p>
         * Create a new convert-to-grey action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        ConvertToGreyAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the convert-to-grey action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the ConvertToGreyAction is triggered.
         * It changes the image to greyscale.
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
            target.getImage().apply(new ConvertToGrey());
            target.repaint();
            target.getParent().revalidate();//revalidate?

            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new ConvertToGreyMacroAction());
            }

            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }

    }

    /**
     * Action for applying a colour channel cycle
     */
    public class ColourChanelCyclingAction extends ImageAction {

        private String name;

        /**
         * Constructor for the colour channel cycling action
         *
         * @param name the channel order name
         * @param icon the icon to display
         * @param desc the tooltip description
         * @param mnemonic the keyboard shortcut key
         */
        ColourChanelCyclingAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
            this.name = name;
        }

        /**
         * Perform the colour channel cycling
         *
         * @param e the action event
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

            switch (name) {
                case "BGR":
                    target.getImage().apply(new ColourChanelCycling("BGR"));
                    target.repaint();
                    target.getParent().revalidate();
                    if (Andie.isRecording && Andie.currentMacro != null) {
                        Andie.currentMacro.addAction(new ColourChanelCyclingMacroAction(name));
                    }
                    break;
                case "GRB":
                    target.getImage().apply(new ColourChanelCycling("GRB"));
                    target.repaint();
                    target.getParent().revalidate();
                    if (Andie.isRecording && Andie.currentMacro != null) {
                        Andie.currentMacro.addAction(new ColourChanelCyclingMacroAction(name));
                    }
                    break;

                case "RBG":
                    target.getImage().apply(new ColourChanelCycling("RBG"));
                    target.repaint();
                    target.getParent().revalidate();
                    if (Andie.isRecording && Andie.currentMacro != null) {
                        Andie.currentMacro.addAction(new ColourChanelCyclingMacroAction(name));
                    }
                    break;
                case "GBR":// was BRG
                    target.getImage().apply(new ColourChanelCycling("BRG"));
                    target.repaint();
                    target.getParent().revalidate();
                    if (Andie.isRecording && Andie.currentMacro != null) {
                        Andie.currentMacro.addAction(new ColourChanelCyclingMacroAction(name));
                    }
                    break;
                case "BRG":// was GBR
                    target.getImage().apply(new ColourChanelCycling("GBR"));
                    target.repaint();
                    target.getParent().revalidate();
                    if (Andie.isRecording && Andie.currentMacro != null) {
                        Andie.currentMacro.addAction(new ColourChanelCyclingMacroAction(name));
                    }
                    break;
                case "RGB":
                    target.getImage().apply(new ColourChanelCycling("RGB"));
                    target.repaint();
                    target.getParent().revalidate();
                    if (Andie.isRecording && Andie.currentMacro != null) {
                        Andie.currentMacro.addAction(new ColourChanelCyclingMacroAction(name));
                    }
                    break;
                default:
                    break;
            }

            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }
    }

    /**
     * Action for inverting image colours
     */
    public class ColourInversionAction extends ImageAction {

        /**
         * Constructor for the colour inversion action
         *
         * @param name the action name
         * @param icon the action icon
         * @param desc the tooltip description
         * @param mnemonic the keyboard shortcut key
         */
        public ColourInversionAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * Perform the colour inversion
         *
         * @param e the action event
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
            // Apply the color inversion filter
            target.getImage().apply(new Image_Inversion());
            target.repaint();
            target.getParent().revalidate();

            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new ColourInversionMacroAction());
            }

            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }
    }

    public class BrightnessAndContrastAction extends ImageAction {

        BrightnessAndContrastAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (!FileActions.getHasImage()) {
                JOptionPane.showMessageDialog(
                        null,
                        bundle.getString("Oops, no image has been opened. Please open an image and try again."),
                        bundle.getString("Error"),
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Panel to hold UI
            JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));

            // Brightness slider
            JLabel brightnessLabel = new JLabel(bundle.getString("Brightness 0%"));
            JSlider brightnessSlider = new JSlider(-100, 100, 0);
            brightnessSlider.setMajorTickSpacing(50);
            brightnessSlider.setMinorTickSpacing(10);
            brightnessSlider.setPaintTicks(true);
            brightnessSlider.setPaintLabels(true);

            // Contrast slider
            JLabel contrastLabel = new JLabel(bundle.getString("Contrast 100%"));
            JSlider contrastSlider = new JSlider(0, 200, 100);
            contrastSlider.setMajorTickSpacing(50);
            contrastSlider.setMinorTickSpacing(10);
            contrastSlider.setPaintTicks(true);
            contrastSlider.setPaintLabels(true);

            panel.add(new JLabel(bundle.getString("Brightness (-100% to 100%):")));
            panel.add(brightnessLabel);
            panel.add(brightnessSlider);

            panel.add(new JLabel(bundle.getString("Contrast (0% to 200%):")));
            panel.add(contrastLabel);
            panel.add(contrastSlider);

            // Update labels when sliders move
            ChangeListener labelUpdater = evt -> {
                brightnessLabel.setText(bundle.getString("Brightness: ") + brightnessSlider.getValue() + "%");
                contrastLabel.setText(bundle.getString("Contrast: ") + contrastSlider.getValue() + "%");
            };
            brightnessSlider.addChangeListener(labelUpdater);
            contrastSlider.addChangeListener(labelUpdater);

            // Show dialog and apply changes only if OK is pressed
            int result = JOptionPane.showConfirmDialog(
                    null, panel, bundle.getString("Adjust Brightness and Contrast"),
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
            );

            if (result == JOptionPane.OK_OPTION) {
                int brightness = brightnessSlider.getValue();
                int contrast = contrastSlider.getValue();

                BrightnessAndContrast op = new BrightnessAndContrast(brightness, contrast);

                target.getImage().apply(op);  // Set the new image
                target.repaint();  // Refresh the GUI
                target.getParent().revalidate();

                //Add to macro recording if active
                if (Andie.isRecording && Andie.currentMacro != null) {
                    Andie.currentMacro.addAction(new BrightnessAndContrastMacroAction(brightness, contrast));
                }

                Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);

            }
        }
    }
}
