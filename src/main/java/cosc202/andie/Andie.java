package cosc202.andie;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import static cosc202.andie.DatabaseSetup.createDatabase;
import javax.swing.UIManager;

import java.awt.*;
import static java.awt.Color.black;
import static java.awt.Color.white;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseWheelEvent;
import javax.swing.*;
import java.beans.*;
import java.util.Locale;
import java.util.ResourceBundle;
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
 * @author Steven Mills
 * @version 1.0
 */
public class Andie {
   
    // The main content area is an ImagePanel

    private static ImagePanel imagePanel = new ImagePanel();
    //private static Locale choiceLocale = Locale.getDefault(); 
    private static Locale choiceLocale = Locale.getDefault(); //for testing
    public static JPanel putImagePanelOn = new JPanel();
    private static ResourceBundle bundle = ResourceBundle.getBundle("Bundle");;
    private static JFrame frame;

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
        frame.dispose();
    }
        Locale.setDefault(Locale.forLanguageTag(Andie.getLocale()));
        //dtatabase setup
        DatabaseSetup.createDatabase();
        
        // Set up the main GUI frame
         frame = new JFrame("ANDIE");

        //-------------------------------------------ScrollBar Feature--------------------------------------------
        JPanel scrollMenuPanel = new JPanel();
        //scrollMenuPanel.setBackground(new Color(71, 71, 71));
        JLabel testLabelMenuPanelScroll = new JLabel();
        scrollMenuPanel.add(testLabelMenuPanelScroll);
        scrollMenuPanel.setVisible(true);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize(); // holds width and height
        //scrollMenuPanel.setSize(screenSize.width, screenSize.height);
        //scrollMenuPanel.setPreferredSize(new Dimension((screenSize.width/10), screenSize.height));
        JScrollPane scrollplaneMain = new JScrollPane(scrollMenuPanel);
        scrollplaneMain.setPreferredSize(new Dimension(screenSize.width / 2, screenSize.height));
        scrollMenuPanel.setLayout(new BoxLayout(scrollMenuPanel, BoxLayout.Y_AXIS)); //layout down the y axis 

//        //GridBagSetup
//        GridBagConstraints gb = new GridBagConstraints();
//
//        //first thing 
//        gb.gridx = 0; //col
//        gb.gridy = GridBagConstraints.NORTH;; //go to the next row automatatically
//        gb.fill = GridBagConstraints.VERTICAL; // Components stretch v
//        gb.insets = new Insets(5, 5, 5, 5); // Add spacing

        JLabel rHSMenuTitle = new JLabel(bundle.getString("Menu"), SwingConstants.CENTER);
        rHSMenuTitle.setFont(new Font("Arial", Font.PLAIN, 28));
        rHSMenuTitle.setForeground(white);
        rHSMenuTitle.setBorder(new EmptyBorder(10, 20, 10, 20));
        scrollMenuPanel.add(rHSMenuTitle);

//--------------------------------------Making The image pane and adding so far-----------------------------------------
        Image image = ImageIO.read(Andie.class.getClassLoader().getResource("icon.png")); // for icon
        frame.setIconImage(image); // puts icon in the jframe
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // The main content area is an ImagePanel
        //ImagePanel imagePanel = new ImagePanel();
        //imagePanel.setBackground(new Color(153, 153, 153));
        ImageAction.setTarget(imagePanel);  // target?
        JScrollPane scrollPane = new JScrollPane(imagePanel); //creates a new scroll pane

        frame.add(scrollplaneMain, BorderLayout.EAST);

        //------------Create a new jpanel to put the image panel onto----- hopefully!!----------------------
        //putImagePanelOn.setVisible(true);
        //putImagePanelOn.setBackground(new Color (153, 153, 153));
        //putImagePanelOn.setVisible(false);
        putImagePanelOn.setLayout(new BorderLayout());
        putImagePanelOn.setPreferredSize(new Dimension((screenSize.width / 2), screenSize.height));
        putImagePanelOn.setBorder(new EmptyBorder(30, 60, 30, 60));
        putImagePanelOn.add(scrollPane, BorderLayout.CENTER);
        putImagePanelOn.setBorder(BorderFactory.createEmptyBorder());
        //then adds this to the frame
        //frame.add(putImagePanelOn, BorderLayout.EAST);

        //--------------------------------------Making the Menu Resizeable-----------------------------------------
        //JSplitPane menuSplitPane = new JSplitPane(SwingConstants.VERTICAL, putImagePanelOn, scrollplaneMain);
        JSplitPane menuSplitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, putImagePanelOn, scrollplaneMain);//must be null not put image on panel thing bc otherwise wieght dimention potioing bit wont work
        menuSplitPane.setResizeWeight(0.9); // Allocates 10% to the menu, 90% to the image
        //menuSplitPane.setDividerLocation(.2);
        frame.add(menuSplitPane);
        //------------------Make the image resize as the menu side bar is pulled out and in ---------------- 

        // Add in menus for various types of action the user may perform.
        JMenuBar menuBar = new JMenuBar();
        //menuBar.setForeground(white);
        //menuBar.setBackground(new Color(71, 71, 71));
        menuBar.setBorder(new EmptyBorder(10, 20, 10, 20));
        //menuBar.setForeground(white);
        //menuBar.setOpaque(true);//need this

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

        // Actions that affect the representation of colour in the image
//        DisplayPreferenceActions dispPrefAct = new DisplayPreferenceActions();
//        menuBar.add(dispPrefAct.createMenu());
//        menuBar.setForeground(white);

        //--------------------------------Adding toggles and hidden panel to the scroll menu panel------------------------------------------------
        JToggleButton fileMenuToggle = new JToggleButton("▶ " + (bundle.getString("FileMenu")));

        JPanel hiddenFileMenu = new JPanel();
        hiddenFileMenu.setLayout(new BoxLayout(hiddenFileMenu, BoxLayout.Y_AXIS ));
        hiddenFileMenu.setAlignmentX(Component.LEFT_ALIGNMENT);//aligns to left
        hiddenFileMenu.setVisible(false);

        ///get file menu from file actions
        FileActions fileActions2 = new FileActions();
        JPanel fileMenuPanel = fileActions2.createPanelMenu();
        fileMenuPanel.setLayout(new BoxLayout(fileMenuPanel, BoxLayout.Y_AXIS ));
        hiddenFileMenu.add(fileMenuPanel);

        // Action listener for all menu toggles :p
        fileMenuToggle.addActionListener(new ActionListener() {
            //ActionListener togleClickListener = new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == fileMenuToggle && !hiddenFileMenu.isVisible()) {
                    hiddenFileMenu.setVisible(true);
                    fileMenuToggle.setText("▼ " +(bundle.getString("FileMenu")));
                    hiddenFileMenu.revalidate();
                    hiddenFileMenu.repaint();
                } else if (e.getSource() == fileMenuToggle && hiddenFileMenu.isVisible()) {
                    hiddenFileMenu.setVisible(false);
                    fileMenuToggle.setText("▶ " +(bundle.getString("FileMenu")));

                    hiddenFileMenu.revalidate();
                    hiddenFileMenu.repaint();
                }
                scrollMenuPanel.revalidate(); // recalculates its layout
                scrollMenuPanel.repaint(); // shows new

            }
        });
        
        // make mouse zoom work
        
        scrollMenuPanel.add(fileMenuToggle);
        scrollMenuPanel.add(hiddenFileMenu);

        frame.setJMenuBar(menuBar);
        frame.pack();
        frame.setExtendedState(frame.MAXIMIZED_BOTH);
        frame.setVisible(true);
        //frame.setBackground(new Color(65,65,65));

    }

    /**
     * <p>
     * Main entry point to the ANDIE program.
     * </p>
     *
     * <p>
     * Creates and launches the main GUI in a separate thread. As a result, this
     * is essentially a wrapper around {@code createAndShowGUI()}. .
     * </p>
     *
     * @param args Command line arguments, not currently used
     * @throws Exception If something goes awry
     * @see #createAndShowGUI()
     */
    public static void main(String[] args) throws Exception {
        
      
        javax.swing.SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(new FlatDarkLaf());
                createAndShowGUI();
            } catch (Exception ex) {
                ex.printStackTrace();
                System.exit(1);
            }
        });
    }



//    public void mouseWheelMoved(MouseWheelEvent e) {
//        int amountMoved = e.getWheelRotation();
//        if (e.isControlDown()) {
//            if (amountMoved > 0) {
//                double currentZoom = imagePanel.getZoom();
//                imagePanel.setZoom(currentZoom + amountMoved);
//            } else if (amountMoved < 0) {
//                double currentZoom = imagePanel.getZoom();
//                imagePanel.setZoom(currentZoom - amountMoved);
//
//            }
//            imagePanel.invalidate();
//            imagePanel.revalidate();
//            imagePanel.repaint();
//        }
//    }

    public static void setLocale(String myLang){
        Andie.choiceLocale =  Locale.forLanguageTag(myLang);

        
    }
    public static String getLocale(){
        return Andie.choiceLocale.getLanguage();
    }
}