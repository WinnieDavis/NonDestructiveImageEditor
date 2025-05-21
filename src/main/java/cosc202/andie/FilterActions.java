package cosc202.andie;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * <p>
 * Actions provided by the Filter menu.
 * </p>
 *
 * <p>
 * The Filter menu contains actions that update each pixel in an image based on
 * some small local neighbourhood. This includes a mean filter (a simple blur)
 * in the sample code, but more operations will need to be added. .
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
public class FilterActions {

    /**
     * A list of actions for the Filter menu.
     */
    protected ArrayList<Action> actions;
    protected ArrayList<Action> sorbelFilters;
    protected ArrayList<Action> embossDirectional;
    private ResourceBundle bundle = ResourceBundle.getBundle("Bundle");

    /**
     * <p>
     * Create a set of Filter menu actions.
     * </p>
     */
    public FilterActions() {
        actions = new ArrayList<>();
        Locale.setDefault(Locale.forLanguageTag(Andie.getLocale()));
        // ctrl
        actions.add(new MeanFilterAction(bundle.getString("Mean filter"), null, bundle.getString("Apply a mean filter"), KeyEvent.VK_M));
        //shift
        actions.add(new SharpenFilterAction(bundle.getString("Sharpen filter"), null, bundle.getString("Apply a sharpen filter"), KeyEvent.VK_S));
        //alt
        actions.add(new GaussianBlurAction(bundle.getString("Gaussian blur"), null, ("Apply a Gaussian blur"), KeyEvent.VK_G));
        // shift
        actions.add(new MedianFilterAction(bundle.getString("Median Filter"), null, bundle.getString("Apply a Median Filter"), KeyEvent.VK_E));
        
        actions.add(new RandomScatteringAction(bundle.getString("Random Scattering"), null, bundle.getString("Apply a Random Scattering Filter"), KeyEvent.VK_R));

        sorbelFilters = new ArrayList<>();

        //All shift shortcuts
        sorbelFilters.add(new SobelFilterAction(bundle.getString("Combined Sobel filter"), null, bundle.getString("Apply combined sobel filter"), KeyEvent.VK_C, "sobel"));
        sorbelFilters.add(new SobelFilterAction(bundle.getString("Horizontal Sobel filter"), null, bundle.getString("Apply horizontal sobel filter"), KeyEvent.VK_H, "hori"));
        sorbelFilters.add(new SobelFilterAction(bundle.getString("Vertical Sobel filter"), null, bundle.getString("Apply vertical sobel filter"), KeyEvent.VK_V, "verti"));
        sorbelFilters.add(new SobelFilterAction(bundle.getString("Roberts Cross (Diagonal) Filter"), null, bundle.getString("Apply a roberts cross sobel filter"), KeyEvent.VK_X, "rob"));
        embossDirectional = new ArrayList<>();

        //All alt key shortcuts
        embossDirectional.add(new EmbossDirectionFilterAction("Left to Right", null, "Embosses left to right", KeyEvent.VK_1, "LeftToRight"));
        embossDirectional.add(new EmbossDirectionFilterAction("Right to Left", null, "Embosses right to left", KeyEvent.VK_2, "RightToLeft"));
        embossDirectional.add(new EmbossDirectionFilterAction("Top to Bottom", null, "Embosses top to bottom", KeyEvent.VK_3, "TopToBottom"));
        embossDirectional.add(new EmbossDirectionFilterAction("Bottom to Top", null, "Embosses bottom to top", KeyEvent.VK_4, "BottomToTop"));
        embossDirectional.add(new EmbossDirectionFilterAction("Top-Left", null, "Embosses diagonally from top-left", KeyEvent.VK_5, "TopLeft"));
        embossDirectional.add(new EmbossDirectionFilterAction("Top-Right", null, "Embosses diagonally from top-right", KeyEvent.VK_6, "TopRight"));
        embossDirectional.add(new EmbossDirectionFilterAction("Bottom-Left", null, "Embosses diagonally from bottom-left", KeyEvent.VK_7, "BottomLeft"));
        embossDirectional.add(new EmbossDirectionFilterAction("Bottom-Right", null, "Embosses diagonally from bottom-right", KeyEvent.VK_8, "BottomRight"));

        //shift
        actions.add(new BlockAveragingAction(bundle.getString("Block Average"), null, bundle.getString("Apply a Block Average"), KeyEvent.VK_B));
    }

    /**
     * <p>
     * Create a menu containing the list of Filter actions.
     * </p>
     *
     * @return The filter menu UI element.
     */
    public JMenu createMenu() {
        JMenu fileMenu = new JMenu(bundle.getString("Filter"));
        Font customFont = new Font("SanSerif", Font.PLAIN, 14);
        fileMenu.setForeground(Color.WHITE); // text col
        fileMenu.setFont(customFont);

        for (Action action : actions) {
            JMenuItem menuItem = new JMenuItem(action);
            Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY);

            if (action instanceof MeanFilterAction) {
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.CTRL_DOWN_MASK));//
            } else if (action instanceof GaussianBlurAction) {
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.ALT_DOWN_MASK));//

            } else {
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.SHIFT_DOWN_MASK));//
            }
            fileMenu.add(menuItem);
        }
        JMenu sorbelFiltersMenu = new JMenu((bundle.getString("Edge Detection Filters")));
        for (Action action : sorbelFilters) {
            JMenuItem menuItem = new JMenuItem(action);
            Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY); //getting the value of the key setup above
            if (key != null && key != 0) {  // Only if a valid key is set
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.SHIFT_DOWN_MASK));//
            }
            sorbelFiltersMenu.add(menuItem);
        }
        fileMenu.add(sorbelFiltersMenu);

        JMenu EmbossFiltersMenu = new JMenu((bundle.getString("Directional Emboss Filters")));
        for (Action action : embossDirectional) {
            JMenuItem menuItem = new JMenuItem(action);
            Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY); //getting the value of the key setup above
            if (key != null && key != 0) {  // Only if a valid key is set
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.ALT_DOWN_MASK));//
            }
            EmbossFiltersMenu.add(menuItem);
        }
        fileMenu.add(EmbossFiltersMenu);

        return fileMenu;
    }

    /**
     * <p>
     * Action to blur an image with a mean filter.
     * </p>
     *
     * @see MeanFilter
     */
    public class MeanFilterAction extends ImageAction {

        /**
         * <p>
         * Create a new mean-filter action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        MeanFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the convert-to-grey action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the MeanFilterAction is triggered. It
         * prompts the user for a filter radius, then applies an appropriately
         * sized {@link MeanFilter}.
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

            // Determine the radius - ask the user.
            int radius = 1;

            // Pop-up dialog box to ask for the radius value.
            SpinnerNumberModel radiusModel = new SpinnerNumberModel(1, 1, 10, 1);
            JSpinner radiusSpinner = new JSpinner(radiusModel);
            int option = JOptionPane.showOptionDialog(null, radiusSpinner, bundle.getString("Enter filter radius"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

            // Check the return value from the dialog box.
            if (option == JOptionPane.CANCEL_OPTION) {
                return;
            } else if (option == JOptionPane.OK_OPTION) {
                radius = radiusModel.getNumber().intValue();
            }

            // Create and apply the filter
            target.getImage().apply(new MeanFilter(radius));
            target.repaint();
            target.getParent().revalidate();

            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new MeanFilterMacroAction_1(radius));
            }
            //Andie.allwaysOnMacro.addAction(new MeanFilterMacroAction_1(radius));
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }
    }

    /**
     * <p>
     * Action to blur an image with a mean filter.
     * </p>
     *
     * @see MeanFilter
     */
    public class MedianFilterAction extends ImageAction {

        /**
         * <p>
         * Create a new mean-filter action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        MedianFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the convert-to-grey action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the MeanFilterAction is triggered. It
         * prompts the user for a filter radius, then applies an appropriately
         * sized {@link MeanFilter}.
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

            // Determine the radius - ask the user.
            int radius = 1;

            // Pop-up dialog box to ask for the radius value.
            SpinnerNumberModel radiusModel = new SpinnerNumberModel(1, 1, 10, 1);
            JSpinner radiusSpinner = new JSpinner(radiusModel);
            int option = JOptionPane.showOptionDialog(null, radiusSpinner, bundle.getString("Enter filter radius"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

            // Check the return value from the dialog box.
            if (option == JOptionPane.CANCEL_OPTION) {
                return;
            } else if (option == JOptionPane.OK_OPTION) {
                radius = radiusModel.getNumber().intValue();
            }

            // Create and apply the filter
            target.getImage().apply(new MedianFilter(radius));
            target.repaint();
            target.getParent().revalidate();

            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new MedianFilterMacroAction(radius));
            }
            //Andie.allwaysOnMacro.addAction(new MedianFilterMacroAction(radius));
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }
    }

    public class GaussianBlurAction extends ImageAction {

        GaussianBlurAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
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

            // Determine the radius - ask the user.
            int radius = 1;

            // Pop-up dialog box to ask for the radius value.
            SpinnerNumberModel radiusModel = new SpinnerNumberModel(1, 1, 10, 1);
            JSpinner radiusSpinner = new JSpinner(radiusModel);
            int option = JOptionPane.showOptionDialog(null, radiusSpinner, bundle.getString("Enter filter radius"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

            // Check the return value from the dialog box.
            if (option == JOptionPane.CANCEL_OPTION) {
                return;
            } else if (option == JOptionPane.OK_OPTION) {
                radius = radiusModel.getNumber().intValue();
            }

            // Create and apply the filter
            target.getImage().apply(new GaussianBlur(radius));
            target.repaint();
            target.getParent().revalidate();
            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new GaussianBlurMacroAction(radius));
            }
            //Andie.allwaysOnMacro.addAction(new GaussianBlurMacroAction(radius));
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }
    }

    public class SharpenFilterAction extends ImageAction {

        /**
         */
        SharpenFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         *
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

            // Create and apply the filter
            target.getImage().apply(new SharpenFilter());
            target.repaint();
            target.getParent().revalidate();

            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new SharpenFilterMacroAction());
            }
            //Andie.allwaysOnMacro.addAction(new SharpenFilterMacroAction());
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }

    }

    public class SobelFilterAction extends ImageAction {

        private String type;

        /**
         */
        SobelFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic, String type) {
            super(name, icon, desc, mnemonic);
            this.type = type;
        }

        /**
         *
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

            target.getImage().apply(new SobelFilter(type));
            target.repaint();
            target.getParent().revalidate();

            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new SobelFilterMacroAction(type));
            }
            //Andie.allwaysOnMacro.addAction(new SharpenFilterMacroAction());
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }

    }

    public class EmbossDirectionFilterAction extends ImageAction {

        private String type;

        /**
         */
        EmbossDirectionFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic, String type) {
            super(name, icon, desc, mnemonic);
            this.type = type;
        }

        /**
         *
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

            target.getImage().apply(new EmbossDirectionFilters(type));
            target.repaint();
            target.getParent().revalidate();

            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new EmbossDirectionFilterMacroActions(type));
            }
            //Andie.allwaysOnMacro.addAction(new SharpenFilterMacroAction());
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }

    }

    public class BlockAveragingAction extends ImageAction {

        /**
         * Construct a new BlockAveragingAction.
         *
         * @param name The name of the action (e.g. from a ResourceBundle).
         * @param icon An optional icon for the action.
         * @param desc A short description of the action.
         * @param mnemonic A mnemonic key to associate with the action.
         */
        BlockAveragingAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * Perform the block averaging operation by prompting the user for block
         * size.
         *
         * @param e The triggering event.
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
            JPanel panel = new JPanel(new GridLayout(2, 2));
            JTextField widthField = new JTextField("5");
            JTextField heightField = new JTextField("5");

            panel.add(new JLabel(bundle.getString("Block Width:")));
            panel.add(widthField);
            panel.add(new JLabel(bundle.getString("Block Height:")));
            panel.add(heightField);

            int result = JOptionPane.showConfirmDialog(null, panel,
                    bundle.getString("Enter block size"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            int width = 0;
            int height = 0;
            if (result == JOptionPane.OK_OPTION) {
                try {
                    width = Integer.parseInt(widthField.getText());
                    height = Integer.parseInt(heightField.getText());

                    if (width > 0 && height > 0) {
                        BlockAverage op = new BlockAverage(width, height);
                        target.getImage().apply(op);
                        target.repaint();
                        target.getParent().revalidate();
                    } else {
                        JOptionPane.showMessageDialog(null, bundle.getString("Block size must be greater than 0."));
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, bundle.getString("Please enter valid integers for width and height."));
                }
            }
            if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new BlockAveragingMacroAction(width, height));
            }
            //Andie.allwaysOnMacro.addAction(new SharpenFilterMacroAction());
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }

    }

    /**
     * UI Action to apply random scattering with user-specified radius.
     */
    public class RandomScatteringAction extends ImageAction {

        public RandomScatteringAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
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
            // Set default radius and spinner model
            int radius = 1;
            SpinnerNumberModel radiusModel = new SpinnerNumberModel(1, 1, 100, 1);  // Adjust max value as needed
            JSpinner radiusSpinner = new JSpinner(radiusModel);

            // Show dialog with spinner
            int option = JOptionPane.showOptionDialog(null,radiusSpinner,bundle.getString("Enter filter radius"),JOptionPane.OK_CANCEL_OPTION,JOptionPane.QUESTION_MESSAGE,null,null,null);

            // Handle user input
            if (option == JOptionPane.OK_OPTION) {
                radius = radiusModel.getNumber().intValue();

                // Apply the operation
                target.getImage().apply(new RandomScattering(radius));
                target.repaint();
                target.getParent().revalidate();
                
                 if (Andie.isRecording && Andie.currentMacro != null) {
                Andie.currentMacro.addAction(new RandomScatteringMacroAction(radius));
            }
            //Andie.allwaysOnMacro.addAction(new SharpenFilterMacroAction());
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
            }
        }
    }
}
