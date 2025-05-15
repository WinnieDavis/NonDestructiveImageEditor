package cosc202.andie;

import java.awt.Color;
import static java.awt.Color.WHITE;
import static java.awt.Color.white;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.util.*;
import java.awt.event.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import static javax.swing.Action.SHORT_DESCRIPTION;

/**
 * <p>
 * Actions provided by the File menu.
 * </p>
 *
 * <p>
 * The File menu is very common across applications, and there are several items
 * that the user will expect to find here. Opening and saving files is an
 * obvious one, but also exiting the program.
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
public class FileActions {

    /**
     * A list of actions for the File menu.
     */
    protected ArrayList<Action> actions;
    private ResourceBundle bundle = ResourceBundle.getBundle("Bundle");
    private String[] iconArray = {"/Icons/open.png", "/Icons/save.png", "/Icons/copy.png", "/Icons/export.png", "/Icons/cross.png", "/Icons/lang.png"};
    private String[] descArray = {"Open file", "Save file", "Save a copy", "Export the image", "Exit the program", "Choose the Language"};
    private static boolean hasImageOpen = false;

    public static boolean getHasImage() {
        return hasImageOpen;
    }

    /**
     * <p>
     * Create a set of File menu actions.
     * </p>
     */
    public FileActions() {
        Locale.setDefault(Locale.forLanguageTag(Andie.getLocale()));
        System.out.println("Open: " + bundle.getString("Open"));
        System.out.println("Locale: " + Locale.getDefault());
        actions = new ArrayList<>();
        actions.add(new FileOpenAction(bundle.getString("Open"), null, bundle.getString("Open a file"), KeyEvent.VK_O));
        actions.add(new FileSaveAction(bundle.getString("Save"), null, bundle.getString("Save the file"), KeyEvent.VK_S));
        actions.add(new FileSaveAsAction(bundle.getString("Save As"), null, bundle.getString("Save a copy"), KeyEvent.VK_C));
        actions.add(new FileExportAction(bundle.getString("Export"), null, bundle.getString("Export the image"), KeyEvent.VK_E));
        actions.add(new FileExitAction(bundle.getString("Exit"), null, bundle.getString("Exit the program"), KeyEvent.VK_X));
        actions.add(new LanguageAction(bundle.getString("Language"), null, bundle.getString("Choose the Language"), KeyEvent.VK_L));
    }

    /**
     * <p>
     * Create a menu containing the list of File actions..
     * </p>
     *
     * @return The File menu UI element.
     */
    public JMenu createMenu() {
        JMenu fileMenu = new JMenu(bundle.getString("File"));
        Font customFont = new Font("SanSerif", Font.PLAIN, 14);
        fileMenu.setForeground(Color.WHITE); // text col
        fileMenu.setFont(customFont);

        for (Action action : actions) { // Create a menu item from the action
            JMenuItem menuItem = new JMenuItem(action);
            Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY); //getting the value of the key setup above
            if (key != null && key != 0) {  // Only if a valid key is set
                menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.CTRL_DOWN_MASK));//
            }

            // Create a menu item from the action
            fileMenu.add(menuItem);
        }

        return fileMenu;
    }

    public JPanel createPanelMenu() {
        JPanel fileMenuPanel = new JPanel();
        fileMenuPanel.setLayout(new BoxLayout(fileMenuPanel, BoxLayout.Y_AXIS));
        JMenu fileMenu = createMenu();

        for (int i = 0; i < fileMenu.getItemCount(); i++) {
            System.out.println(i);
            JMenuItem menuItem = fileMenu.getItem(i);
            if (menuItem != null) {
                JButton menuButton = new JButton(menuItem.getText());

                ActionListener[] listeners = menuItem.getActionListeners();
                if (listeners.length > 0) {
                    menuButton.addActionListener(listeners[0]);
                }

                // Try to add icon to the JButton
                try {
                    java.net.URL imageURL = getClass().getResource(iconArray[i]);
                    ImageIcon icon = new ImageIcon(imageURL);
                    menuButton.setIcon(icon);
                } catch (Exception e) {

                    System.err.println("Cannot add icon for button: " + menuItem.getText());
                }
                menuButton.setText("");
                menuButton.setToolTipText(descArray[i]);
                fileMenuPanel.add(menuButton);
            }
        }

        return fileMenuPanel;

    }

    /**
     * <p>
     * Action to open an image from file.
     * </p>
     *
     * @see EditableImage#open(String)
     */
    public class FileOpenAction extends ImageAction {

        /**
         * <p>
         * Create a new file-open action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        FileOpenAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the file-open action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the FileOpenAction is triggered. It
         * prompts the user to select a file and opens it as an image.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {

            if (hasImageOpen == true) {
                int result2 = JOptionPane.showConfirmDialog(
                        null,
                        bundle.getString("Wait, You sure you want to open a new image? Any unsaved changes will be lost"),
                        bundle.getString("Warning"),
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);
                if (result2 == JOptionPane.NO_OPTION) {
                    return;
                }
            }
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(target);

            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    String imageFilepath = fileChooser.getSelectedFile().getCanonicalPath();

                    // Validate file type (Make sure it's an image)
                    if (!isValidImageFile(imageFilepath)) {
                        JOptionPane.showMessageDialog(null, bundle.getString("Invalid file type. Please select an image file."),
                                bundle.getString("Error"), JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    target.getImage().open(imageFilepath);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, bundle.getString("Error opening file: ") + ex.getMessage(),
                            bundle.getString("File Open Error"), JOptionPane.ERROR_MESSAGE);
                }
            }

            target.setDimensions(target.getParent().getSize());//my line i added!
            target.getParent().revalidate();
            target.getParent().repaint();
            target.revalidate();
            target.repaint();
            Andie.putImagePanelOn.setVisible(true);
            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
            hasImageOpen = true;
        }

        /**
         * Checks if the file is a valid image format.
         */
        private boolean isValidImageFile(String filepath) {
            String[] validExtensions = {".jpg", ".jpeg", ".png"};
            for (String ext : validExtensions) {
                if (filepath.toLowerCase().endsWith(ext)) {
                    return true;
                }
            }
            return false;
        }

    }

    /**
     * <p>
     * Action to save an image to its current file location.
     * </p>
     *
     * @see EditableImage#save()
     */
    public class FileSaveAction extends ImageAction {

        /**
         * <p>
         * Create a new file-save action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        FileSaveAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the file-save action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the FileSaveAction is triggered. It
         * saves the image to its original filepath.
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
            try {
                target.getImage().save();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, bundle.getString("Error saving file: ") + ex.getMessage(),
                        bundle.getString("File Save Error"), JOptionPane.ERROR_MESSAGE);
            }
        }

    }

    /**
     * <p>
     * Action to save an image to a new file location.
     * </p>
     *
     * @see EditableImage#saveAs(String)
     */
    public class FileSaveAsAction extends ImageAction {

        /**
         * <p>
         * Create a new file-save-as action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        FileSaveAsAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the file-save-as action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the FileSaveAsAction is triggered. It
         * prompts the user to select a file and saves the image to it.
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
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showSaveDialog(target);

            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    String imageFilepath = fileChooser.getSelectedFile().getCanonicalPath();
                    target.getImage().saveAs(imageFilepath);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, bundle.getString("Error saving file: ") + ex.getMessage(),
                            bundle.getString("File Save Error"), JOptionPane.ERROR_MESSAGE);
                }
            }
        }

    }

    /**
     * <p>
     * Action to quit the ANDIE application.
     * </p>
     */
    public class FileExitAction extends AbstractAction {

        /**
         * <p>
         * Create a new file-exit action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        FileExitAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon);
            putValue(SHORT_DESCRIPTION, desc);
            putValue(MNEMONIC_KEY, mnemonic);
        }

        /**
         * <p>
         * Callback for when the file-exit action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the FileExitAction is triggered. It
         * quits the program.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            if (hasImageOpen == true) {
                int result2 = JOptionPane.showConfirmDialog(
                        null,
                        bundle.getString("Wait, You sure you want exit? Any unsaved changes will be lost"),
                        bundle.getString("Warning"),
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);
                if (result2 == JOptionPane.NO_OPTION) {
                    return;
                }
                System.exit(0);
            }

        }
    }

    /**
     * Action to export an image to a user-selected file.
     */
    public class FileExportAction extends ImageAction {

        /**
         * Constructor for the FileExportAction.
         *
         * @param name The name of the action.
         * @param icon An icon to represent the action.
         * @param desc A short description of the action.
         * @param mnemonic A keyboard shortcut key for quick access.
         */
        FileExportAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * Handles the export action when triggered. Opens a file chooser to
         * allow the user to select a save location. Saves the current image to
         * the chosen file path.
         *
         * @param e The event triggering this action.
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
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showSaveDialog(target);

            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    String exportFilePath = fileChooser.getSelectedFile().getCanonicalPath();

                    //checks with user if they wish to continue making a transparent image into a jpg
                    Integer result2 = null;
                    if (target.getColorModel().hasAlpha() && (exportFilePath.toLowerCase().endsWith(".jpg") || exportFilePath.toLowerCase().endsWith(".jpeg"))) {
                        result2 = JOptionPane.showConfirmDialog(null, bundle.getString("""
                                                                      Warning: This image contains transparency, but JPEG does not support transparency.
                                                                      Transparent areas will be saved as black or white depending on the encoder."""),
                                bundle.getString("Transparency Warning"),
                                JOptionPane.YES_NO_OPTION,
                                JOptionPane.WARNING_MESSAGE);
                    }
                    if (result2 == JOptionPane.NO_OPTION) {
                        return;
                    }
                    target.getImage().saveAs(exportFilePath);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, bundle.getString("Error export file ") + ex.getMessage(),
                            bundle.getString("File Export Error"), JOptionPane.ERROR_MESSAGE);
                          
                JOptionPane.showMessageDialog(
                        null,
                        bundle.getString("Oh no, Your export failed. Please try again"),
                        bundle.getString("Error"),
                        JOptionPane.ERROR_MESSAGE
                );

                }
            }
        }
    }

    public class LanguageAction extends ImageAction {

        /**
         * Constructor for the FileExportAction.
         *
         * @param name The name of the action.
         * @param icon An icon to represent the action.
         * @param desc A short description of the action.
         * @param mnemonic A keyboard shortcut key for quick access.
         */
        LanguageAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * Handles the export action when triggered. Opens a file chooser to
         * allow the user to select a save location. Saves the current image to
         * the chosen file path.
         *
         * @param e The event triggering this action.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
//            JOptionPane.showConfirmDialog(null, bundle.getString("Warning: selecting a new langauge will restart the app, do you wish to continue?"),
//                bundle.getString("Language Change"), JOptionPane.YES_OPTION, JOptionPane.WARNING_MESSAGE);

            // warn that progreess will be lost do you wish to continue?
            //if yes redraw and reset locale 
            //if no escape
            String[] languages = {"English", "中文", "한국어"};

            String selected = (String) JOptionPane.showInputDialog(
                    null,
                    bundle.getString("Choose the Language"),
                    bundle.getString("Language Change"),
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    languages,
                    languages[0]
            );

            if (selected != null) {
                int confirm = JOptionPane.showConfirmDialog(
                        null,
                        bundle.getString("Warning"),
                        bundle.getString("Language Change"),
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    switch (selected) {
                        case "English":
                            Andie.setLocale("en");
                            break;
                        case "中文":
                            Andie.setLocale("zh");
                            break;
                        case "한국어":
                            Andie.setLocale("ko");
                            break;
                    }
                    try {
                        Andie.createAndShowGUI();
                    } catch (Exception ex) {
                        Logger.getLogger(FileActions.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }

    }
}
