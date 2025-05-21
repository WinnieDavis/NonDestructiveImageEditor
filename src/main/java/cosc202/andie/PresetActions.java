package cosc202.andie;

import static cosc202.andie.Andie.imagePanel;
import cosc202.andie.FilterActions.MeanFilterAction;
import java.awt.Color;
import java.awt.Font;
import java.util.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.*;
import java.util.ResourceBundle;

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
public class PresetActions {

    /**
     * A list of actions for the preset menu.
     */
    protected ArrayList<Action> actions;
    private ResourceBundle bundle = ResourceBundle.getBundle("Bundle");

    /**
     * <p>
     * Create a set of Filter menu actions.
     * </p>
     */
    public PresetActions() {
        actions = new ArrayList<>();
        Locale.setDefault(Locale.forLanguageTag(Andie.getLocale()));
        //shift
        actions.add(new ApplyMacroAction(bundle.getString("Load Preset"), null, bundle.getString("Loads a preset"), KeyEvent.VK_L));

        //both of the following use alt
        actions.add(new RecordMacroAction(bundle.getString("Record Macro"), null, bundle.getString("records a applied edits"), KeyEvent.VK_R));
        actions.add(new StopRecordMacroAction(bundle.getString("End Macro Recording"), null, bundle.getString("ends macro recording and saves"), KeyEvent.VK_E));
        //actions.add(new SaveMacroAction("Save current As Preset", null, "Saves the current edits as a preset", KeyEvent.VK_M, Andie.currentMacro));

    }

    /**
     * <p>
     * Create a menu containing the list of Filter actions.
     * </p>
     *
     * @return The filter menu UI element.
     */
    public JMenu createMenu() {
        JMenu fileMenu = new JMenu("Presets");
        Font customFont = new Font("SanSerif", Font.PLAIN, 14);
        fileMenu.setForeground(Color.WHITE); // text col
        fileMenu.setFont(customFont);

        for (Action action : actions) {
            JMenuItem menuItem = new JMenuItem(action);
            Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY); //getting the value of the key setup above
            if (action instanceof ApplyMacroAction) {
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.SHIFT_DOWN_MASK));//
            } else {  // Only if a valid key is set
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.ALT_DOWN_MASK));//
            }
            fileMenu.add(menuItem);
        }
        return fileMenu;
    }

    public class ApplyMacroAction extends ImageAction {

        ApplyMacroAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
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
            JFileChooser chooser = new JFileChooser(new File("src/main/resources/presets/"));
            chooser.setDialogTitle(bundle.getString("Load Preset"));
            chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Macro Presets (*.ops)", "ops"));

            int result = chooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                File chosenFile = chooser.getSelectedFile();
                String name = chosenFile.getName();

                File presetFile = new File("src/main/resources/presets/", name); // Force loading from presets folder
                Macro loadedMacro = Macro.loadFromFile(presetFile);

                if (loadedMacro != null) {
                    BufferedImage image = target.getImage().getCurrentImage();
                    BufferedImage resultImage = loadedMacro.apply(image);
                    target.getImage().setCurrentImage(resultImage);

                    target.repaint();
                    target.getParent().revalidate();
                } else {
                    JOptionPane.showMessageDialog(null, bundle.getString("Failed to load macro."));
                }
            }
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
        }

    }

    public class SaveMacroAction extends ImageAction {

        private Macro macroToSave;

        SaveMacroAction(String name, ImageIcon icon, String desc, Integer mnemonic, Macro macroToSave) {
            super(name, icon, desc, mnemonic);
            this.macroToSave = macroToSave;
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
            if (macroToSave == null) {
                JOptionPane.showMessageDialog(null,
                        "There is no recorded macro to save.\nPlease record some edits first.",
                        bundle.getString("Nothing to Save"),
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            JFileChooser chooser = new JFileChooser(new File("src/main/resources/presets/"));
            chooser.setDialogTitle(bundle.getString("Save Preset"));
            chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Macro Presets (*.ops)", "ops"));

            int result = chooser.showSaveDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                String name = chooser.getSelectedFile().getName();

                if (!name.toLowerCase().endsWith(".ops")) {
                    name += ".ops";
                }

                File presetFile = new File("src/main/resources/presets/", name);

                // Get current image from target
                BufferedImage currentImage = target.getImage().getCurrentImage();

                macroToSave.saveToFile(presetFile);

                JOptionPane.showMessageDialog(null, bundle.getString("Macro saved successfully!"));
                Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
            }
        }
    }

    public class RecordMacroAction extends ImageAction {

        RecordMacroAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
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

            Andie.currentMacro = new Macro();   // Start a new macro
            Andie.isRecording = true;
            JOptionPane.showMessageDialog(null, bundle.getString("Macro recording started."));

        }
    }

    public class StopRecordMacroAction extends ImageAction {

        StopRecordMacroAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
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

            if (Andie.isRecording == false) {
                JOptionPane.showMessageDialog(null, bundle.getString("Warning, you have not started recording yet"), bundle.getString("Macro Save Error"), JOptionPane.WARNING_MESSAGE);

            } else {
                Andie.isRecording = false;

                JFileChooser chooser = new JFileChooser(new File("src/main/resources/presets/"));
                chooser.setDialogTitle(bundle.getString("Save Recorded Macro"));
                chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Macro Presets (*.ops)", "ops"));
                int result = chooser.showSaveDialog(null);

                if (result == JFileChooser.APPROVE_OPTION) {
                    String name = chooser.getSelectedFile().getName();
                    if (!name.toLowerCase().endsWith(".ops")) {
                        name += ".ops";
                    }

                    File presetFile = new File("src/main/resources/presets/", name);
                    if (Andie.currentMacro == null) {
                        JOptionPane.showMessageDialog(null,
                                "There is no recorded macro to save.\nPlease record some edits first.",
                                bundle.getString("Nothing to Save"),
                                JOptionPane.WARNING_MESSAGE);

                    } else {
                        Andie.currentMacro.saveToFile(presetFile);
                        JOptionPane.showMessageDialog(null, bundle.getString("Macro saved!"));
                    }

                }
                Andie.isRecording = false;
            }
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);

        }
    }

}
