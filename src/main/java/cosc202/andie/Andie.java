
package cosc202.andie;

import com.formdev.flatlaf.FlatDarkLaf;
import static cosc202.andie.ImageAction.target;
import javax.swing.UIManager;

import java.awt.*;
import static java.awt.Color.white;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.*;
import java.beans.*;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.*;
import javax.swing.border.EmptyBorder;

/**
 * <p>
 * Main class for A Non-Destructive Image Editor (ANDIE).
 * </p>
 *
 * <p>
 * This class is the entry point for the program. It creates a Graphical User
 * Interface (GUI) that provides access to various image editing and processing
 * operations.
 * </p>
 *
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 *
 * @author GroupA
 * @version 1.0
 */

public class Andie {

    // The main content area is an ImagePanel
    public static BufferedImage previewImageForPresets = null;

    public static boolean isRecording = false;
    public static Macro currentMacro = null;
    //public static Macro allwaysOnMacro = new Macro();
    public static ImagePanel imagePanel = new ImagePanel();
    //private static Locale choiceLocale = Locale.getDefault(); 
    private static Locale choiceLocale = Locale.getDefault();
    public static JPanel putImagePanelOn = new JPanel();
    private static ResourceBundle bundle = ResourceBundle.getBundle("Bundle");

    private static transient JFrame frame;
    private static transient JFrame loadFrame = new JFrame();
    public static transient JPanel presetPanelMiniIms = new JPanel(); // to refresh late
    public static transient JPanel presetPanelWrapper = new JPanel();
    public static transient JLabel noPresetsLabel = new JLabel("");
    public static transient MacroOrganiser presetOrganiser = new MacroOrganiser();
    private static Boolean viewOriginal = false;

    public static JPanel getMiniPanel() {
        return presetPanelMiniIms;
    }

    /**
     * <p>
     * Launches the main GUI for the ANDIE program.
     * </p>
     *
     * <p>
     * This method sets up an interface consisting of an active image (an
     * {@code ImagePanel}) and various menus which can be used to trigger
     * operations to load, save, edit, etc. These operations are implemented
     * {@link ImageOperation}s and triggered via {@code ImageAction}s grouped by
     * their general purpose into menus.
     * </p>
     *
     * @see ImagePanel
     * @see ImageAction
     * @see ImageOperation
     * @see FileActions
     * @see EditActions
     * @see ViewActions
     * @see FilterActions
     * @see ColourActions
     *
     * @throws Exception if something goes wrong.
     */
    public static void createAndShowGUI() throws Exception {
        if (frame != null) {
            Andie.frame.dispose();
            Andie.loadFrame = new JFrame();
            Andie.putImagePanelOn = new JPanel();
            Andie.presetPanelWrapper = new JPanel();

        }

        SwingUtilities.invokeLater(() -> {
            try {
                LoadingScreen.showLoadingScreen();
            } catch (InterruptedException ex) {
                Logger.getLogger(Andie.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
        Thread.sleep(1000);

        frame = new JFrame("ANDIE");
        frame.setFocusTraversalPolicy(new DefaultFocusTraversalPolicy()); // my box layout was causing issues

        setUpDatabase();
        addIcon();
        biuldPanelForMainImage();
        biuldMenuBar();
        biuldToolBar();

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        File presetDir = new File("presets");
        if (!presetDir.exists()) {
            presetDir.mkdirs();
        }

    }
    /**
     Sets up data base to be used at a later dat
     * @throws java.sql.SQLException*/
    public static void setUpDatabase() throws SQLException {
        Locale.setDefault(Locale.forLanguageTag(Andie.getLocale()));
        //dtatabase setup
        DatabaseSetup.createDatabase();

    }
    /**Adds the andie icon at the top of the windo
     * @throws java.io.IOException*/
    public static void addIcon() throws IOException {
        Image image = ImageIO.read(Andie.class.getClassLoader().getResource("icon.png")); // for icon
        frame.setIconImage(image); // puts icon in the jframe
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageAction.setTarget(imagePanel);  // target?
    }

    /**Builds the  panel for the image to go onto*/
    public static void biuldPanelForMainImage() {
        //Create a new jpanel to put the image panel onto
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize(); // holds width and height
        putImagePanelOn.setLayout(new BorderLayout());
        putImagePanelOn.setPreferredSize(new Dimension((screenSize.width / 2), screenSize.height));
        putImagePanelOn.setBorder(new EmptyBorder(30, 60, 30, 60));
        JScrollPane scrollPane = new JScrollPane(imagePanel); //creates a new scroll pane
        putImagePanelOn.add(scrollPane, BorderLayout.CENTER);
        putImagePanelOn.setBorder(BorderFactory.createEmptyBorder());
    }

    /**Sets up the menu bar at the top of the GUI, this has drop down actions to select from */
    public static void biuldMenuBar() {
//Make the image resize as the menu side bar is pulled out and in
        // Add in menus for various types of action the user may perform.
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBorder(new EmptyBorder(10, 20, 10, 20));

        // File menus are pretty standard, so things that usually go in File menus go here.
        FileActions fileActions = new FileActions();
        menuBar.add(fileActions.createMenu());

        // Likewise Edit menus are very common, so should be clear what might go here.
        EditActions editActions = new EditActions();
        menuBar.add(editActions.createMenu());

        // View actions control how the image is displayed, but do not alter its actual content
        ViewActions viewActions = new ViewActions();
        menuBar.add(viewActions.createMenu());

        // Filters apply a per-pixel operation to the image, generally based on a local window
        FilterActions filterActions = new FilterActions();
        menuBar.add(filterActions.createMenu());

        // Actions that affect the representation of colour in the image
        ColourActions colourActions = new ColourActions();
        menuBar.add(colourActions.createMenu());
        //menuBar.setForeground(white);

        // Actions that involve presets
        PresetActions presetActions = new PresetActions();
        menuBar.add(presetActions.createMenu());

        frame.setJMenuBar(menuBar);
        frame.pack();
        frame.setExtendedState(frame.MAXIMIZED_BOTH);
        frame.setVisible(true);
    } 
private static class ScrollListener implements ComponentListener {
    @Override
    public void componentResized(ComponentEvent e) {
        target.setDimensions(target.getParent().getSize());
    }

    @Override
    public void componentMoved(ComponentEvent e) {}

    @Override
    public void componentShown(ComponentEvent e) {}

    @Override
    public void componentHidden(ComponentEvent e) {}
}


    /** Sets up the toolbar with quick actions that have icons to click on, and can be minimised. The panel also has presets on it that can be scrolled if they 
     * become bigger than the size of the screen*/

    public static void biuldToolBar() {
        //-------------------------------------------ScrollBar Feature--------------------------------------------
        JPanel scrollMenuPanel = new JPanel();
        //scrollMenuPanel.setBackground(new Color(71, 71, 71));
        scrollMenuPanel.setVisible(true);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize(); // holds width and height
        JScrollPane scrollplaneMain = new JScrollPane(scrollMenuPanel);
        
  ScrollListener cl = new ScrollListener();
scrollplaneMain.addComponentListener(cl);

  
        
        
        
        scrollplaneMain.setPreferredSize(new Dimension(screenSize.width / 2, screenSize.height));
        scrollMenuPanel.setLayout(new BoxLayout(scrollMenuPanel, BoxLayout.Y_AXIS)); //layout down the y axis 

        JLabel rHSMenuTitle = new JLabel("ToolBar", SwingConstants.CENTER);
        rHSMenuTitle.setBorder(new EmptyBorder(2, 10, 4, 10));
        rHSMenuTitle.setFont(new Font("Arial", Font.BOLD, 26));
        rHSMenuTitle.setForeground(Color.WHITE);
        rHSMenuTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel tooBarTitlPanel = new JPanel();
        tooBarTitlPanel.setLayout(new BoxLayout(tooBarTitlPanel, BoxLayout.Y_AXIS));
        tooBarTitlPanel.setOpaque(false);

        rHSMenuTitle.setAlignmentX(Component.CENTER_ALIGNMENT); // center within BoxLayout
        tooBarTitlPanel.add(rHSMenuTitle);

        scrollMenuPanel.setBackground(new Color(50, 50, 50));
        scrollMenuPanel.setLayout(new BoxLayout(scrollMenuPanel, BoxLayout.Y_AXIS));
        scrollMenuPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollMenuPanel.setAlignmentY(Component.TOP_ALIGNMENT);

        frame.add(scrollplaneMain, BorderLayout.EAST);
        //Making the Menu Resizeable
        JSplitPane menuSplitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, putImagePanelOn, scrollplaneMain);//must be null not put image on panel thing bc otherwise wieght dimention potioing bit wont work
        menuSplitPane.setResizeWeight(0.9); // Allocates 10% to the menu, 90% to the image
        frame.add(menuSplitPane);

        // JPanel quickActionsPanel = new JPanel();
        JToggleButton quickActionsPanelTitle = new JToggleButton("▶ " + ("Quick Actions"));
        quickActionsPanelTitle.setBorder(new EmptyBorder(10, 20, 10, 20));
        quickActionsPanelTitle.setFont(new Font("Arial", Font.BOLD, 20));
        quickActionsPanelTitle.setForeground(Color.WHITE);

        JPanel hiddenFileMenu = new JPanel();
        hiddenFileMenu.setLayout(new BoxLayout(hiddenFileMenu, BoxLayout.Y_AXIS));
        hiddenFileMenu.setAlignmentX(Component.LEFT_ALIGNMENT);//aligns to left
        hiddenFileMenu.setVisible(false);
        //hiddenFileMenu.setOpaque(false);
        hiddenFileMenu.setBackground(new Color(50, 50, 50));

        quickActionsPanelTitle.setBackground(new Color(70, 70, 70));
        quickActionsPanelTitle.setForeground(Color.WHITE);
        //quickActionsPanelTitle.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        quickActionsPanelTitle.setFont(new Font("Arial", Font.BOLD, 20));
        quickActionsPanelTitle.setForeground(Color.WHITE);
        //DELECTE fileMenuToggle.setFocusPainted(false);
        quickActionsPanelTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        noPresetsLabel.setVisible(true);

        ///get file menu from file actions
        FileActions fileActions2 = new FileActions();

        // ADD extra Original view button----------------
        JPanel fileMenuPanel = fileActions2.createPanelMenu();

        //---------------
        JButton menuItem3 = new JButton("");
        java.net.URL imageURL = FileActions.class.getResource("/Icons/eye.png");
        ImageIcon icon = new ImageIcon(imageURL);
        menuItem3.setIcon(icon);
        menuItem3.setToolTipText("Hold to view original image");
        fileMenuPanel.add(menuItem3);
        fileMenuPanel.setLayout(new GridLayout(0, 2, 10, 10)); // 0 rows (auto), 2 columns, 10px gap
        fileMenuPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        fileMenuPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel centeredFileMenu = new JPanel();
        centeredFileMenu.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0)); // center-align it
        centeredFileMenu.setOpaque(false); // keep background invisible
        centeredFileMenu.add(fileMenuPanel); // your 2-column button grid

        hiddenFileMenu.add(centeredFileMenu);

        JPanel fileMenuSection = new JPanel();
        fileMenuSection.setLayout(new BoxLayout(fileMenuSection, BoxLayout.Y_AXIS));
        fileMenuSection.setOpaque(false);
        fileMenuSection.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        fileMenuSection.setAlignmentX(Component.CENTER_ALIGNMENT);
        quickActionsPanelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        fileMenuSection.add(quickActionsPanelTitle);
        hiddenFileMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        fileMenuSection.add(hiddenFileMenu);
        hiddenFileMenu.setVisible(true);
        quickActionsPanelTitle.setText("▼ " + ("Quick Actions"));

        // Action listener for all menu toggles :p
        quickActionsPanelTitle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == quickActionsPanelTitle && !hiddenFileMenu.isVisible()) {
                    hiddenFileMenu.setVisible(true);
                    quickActionsPanelTitle.setText("▼ " + ("Quick Actions"));
                    hiddenFileMenu.revalidate();
                    hiddenFileMenu.repaint();
                } else if (e.getSource() == quickActionsPanelTitle && hiddenFileMenu.isVisible()) {
                    hiddenFileMenu.setVisible(false);
                    quickActionsPanelTitle.setText("▶ " + "Quick Actions");

                    hiddenFileMenu.revalidate();
                    hiddenFileMenu.repaint();
                }
                scrollMenuPanel.revalidate(); // recalculates its layout
                scrollMenuPanel.repaint(); // shows new

            }
        });

        //making a preset panel
        JPanel presetPanel = new JPanel();
        JToggleButton presetPanelTitle = new JToggleButton("▼ Presets");
        presetPanelTitle.setBorder(new EmptyBorder(10, 20, 10, 20));

        //adding the  mini macro images
        presetPanelMiniIms.setLayout(new BoxLayout(presetPanelMiniIms, BoxLayout.Y_AXIS));
        presetPanelMiniIms.setBorder(new EmptyBorder(10, 10, 40, 40));
        Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);

// 4. Styled preset panel
        presetPanelWrapper.setLayout(new BorderLayout());
        presetPanelWrapper.setBackground(new Color(60, 60, 60));
        presetPanelWrapper.setBorder(new EmptyBorder(10, 10, 10, 10));
        noPresetsLabel.setVisible(true);

        presetPanelTitle.setFont(new Font("Arial", Font.BOLD, 20));
        presetPanelTitle.setForeground(Color.WHITE);
        presetPanelWrapper.add(presetPanelTitle, BorderLayout.NORTH);

        presetPanelMiniIms.setLayout(new BoxLayout(presetPanelMiniIms, BoxLayout.Y_AXIS));
        presetPanelMiniIms.setOpaque(false);
        presetPanelWrapper.add(presetPanelMiniIms, BorderLayout.CENTER);

        presetPanelTitle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == presetPanelTitle && !presetPanelMiniIms.isVisible()) {
                    presetPanelTitle.setText("▼ " + "Presets");
                    presetPanelMiniIms.setVisible(true);

                } else if (e.getSource() == presetPanelTitle && presetPanelMiniIms.isVisible()) {
                    presetPanelWrapper.setOpaque(false);
                    presetPanelTitle.setText("▶ " + "Presets");
                    presetPanelMiniIms.setVisible(false);
                    noPresetsLabel.setVisible(false);
                }

                presetPanelMiniIms.repaint();
                presetPanelMiniIms.revalidate();

            }
        });

//Adding to scrollMenuPanel
        scrollMenuPanel.removeAll();
        scrollMenuPanel.add(Box.createVerticalStrut(8));

        menuItem3.addMouseListener(new MouseAdapter() {

            @Override
            /**sets boolean to see original image*/
            public void mousePressed(MouseEvent e) {
                System.out.println("clicked ");
                if (FileActions.getHasImage() == false) {
                    JOptionPane.showMessageDialog(
                            null,
                            bundle.getString("Oops, no image has been opened. Please open an image and try again."),
                            bundle.getString("Error"),
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                imagePanel.isShowingOriginal = true;
         
                imagePanel.repaint();

            }

            @Override
            /**
             * Sets boolean to un-see original image after click
             */
            public void mouseReleased(MouseEvent e) {
                 System.out.println("released ");
                imagePanel.isShowingOriginal = false;
                imagePanel.repaint();

            }

        });
        //JPanel originalViewWrap = new JPanel();
        // originalViewWrap.add(viewOriginalPic);

        scrollMenuPanel.add(tooBarTitlPanel);
        scrollMenuPanel.add(Box.createVerticalStrut(2));
        scrollMenuPanel.add(presetPanelWrapper);
        scrollMenuPanel.add(Box.createVerticalStrut(16));
        // Container to center everything together
        scrollMenuPanel.add(fileMenuSection);

        scrollMenuPanel.add(Box.createVerticalGlue());
    }

    /** 
     * refreshes the preset thumnails, is called after pretty much every edit is made. also handles resizing them 
     * @param presetPanelMiniIms
     */
    public static void refreshPresetThumbnails(JPanel presetPanelMiniIms) {
        presetPanelMiniIms.removeAll();

        try {

            presetOrganiser.loadAllMacrosFromFolder(new File("src/main/resources/presets/"));

            BufferedImage baseForPreview = EditableImage.deepCopy(imagePanel.getImage().getCurrentImage());

            if (baseForPreview == null) {
                //System.err.println("No current image to generate presets from.");
                JLabel msg = new JLabel("Open image to view presets");
                msg.setForeground(Color.WHITE);
                msg.setAlignmentX(Component.CENTER_ALIGNMENT);
                presetPanelMiniIms.add(msg);
                presetPanelMiniIms.revalidate();
                presetPanelMiniIms.repaint();
                return;
            }

            Map<String, ImageIcon> previews = presetOrganiser.makePresetPreviews(baseForPreview);
        

            if (previews.isEmpty()) {
                noPresetsLabel = new JLabel("No Presets Saved");
                noPresetsLabel.setForeground(Color.WHITE);
                noPresetsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                presetPanelMiniIms.add(noPresetsLabel);
            } else {
                for (Map.Entry<String, ImageIcon> entry : previews.entrySet()) {
                    String name = entry.getKey();
                    ImageIcon icon = entry.getValue();

                    JPanel previewPanel = new JPanel();
                    previewPanel.setLayout(new BoxLayout(previewPanel, BoxLayout.Y_AXIS));
                    previewPanel.setOpaque(false);
                    previewPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

                    JLabel iconLabel = new JLabel(icon);
                    iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

                    JLabel nameLabel = new JLabel(name);
                    nameLabel.setForeground(Color.WHITE);
                    nameLabel.setFont(new Font("Arial", Font.PLAIN, 12));
                    nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    nameLabel.setBorder(BorderFactory.createEmptyBorder(4, 5, 2, 5));

                    iconLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                    iconLabel.addMouseListener(new java.awt.event.MouseAdapter() {

                        @Override
                        public void mouseClicked(java.awt.event.MouseEvent evt) {
                            for (Macro macro : presetOrganiser.getMacroList()) {
                                if (macro.getName() != null && macro.getName().equals(name)) {
                                    BufferedImage original = imagePanel.getImage().getCurrentImage();
                                    BufferedImage result = macro.apply(original); //want to apply with no operations
                                    imagePanel.getImage().apply(macro); // This will push macro onto the stack


                                    if (result != null) {
                                        imagePanel.getImage().setCurrentImage(result);
                                        imagePanel.repaint();
                                        // DO NOT refresh thumbnails here
                                    } else {
                                        System.err.println("Macro application failed for: " + macro.getName());
                                    }
                                    break;
                                }
                            }
                            Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
                        }

                    });

                    previewPanel.add(iconLabel);
                    previewPanel.add(nameLabel);
                    presetPanelMiniIms.add(previewPanel);
                }
            }

            presetPanelMiniIms.revalidate();
            presetPanelMiniIms.repaint();

        } catch (Exception ex) {

        }
    }

    /**
     * Main
     */
    public static void main(String[] args) throws Exception {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
            UIManager.put("FocusTraversalPolicyProvider", false);
            createAndShowGUI();
        } catch (Throwable e) {
            System.err.println("FlatLaf not available, using default Look & Feel.");
            e.printStackTrace();
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                System.err.println("Failed to set system Look & Feel.");
            }
        }
    }
    
     /**
     * Sets the locale for mulilingual
     * @param myLang
     */
    public static void setLocale(String myLang) {
        Andie.choiceLocale = Locale.forLanguageTag(myLang);

    }
    
     /**
     * gets the locale for multilingual
     * @return 
     */
    public static String getLocale() {
        return Andie.choiceLocale.getLanguage();
    }
}//add
//add
