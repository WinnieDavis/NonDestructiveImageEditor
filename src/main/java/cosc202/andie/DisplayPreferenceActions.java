///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template . .
// */
//package cosc202.andie;
//
////import com.formdev.flatlaf.FlatDarkLaf;
////import com.formdev.flatlaf.FlatLightLaf;
////import static cosc202.andie.ImageAction.target;
////import static cosc202.andie.ThemeChange.switchThemeModes;
//import java.awt.BorderLayout;
//import java.awt.Color;
//import java.awt.FlowLayout;
//import java.awt.Font;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.awt.event.KeyEvent;
//import java.util.ArrayList;
//import java.util.Locale;
//import java.util.ResourceBundle;
//import javax.swing.AbstractAction;
//import javax.swing.Action;
//import static javax.swing.Action.MNEMONIC_KEY;
//import static javax.swing.Action.SHORT_DESCRIPTION;
//import javax.swing.ImageIcon;
//import javax.swing.JButton;
//import javax.swing.JDialog;
//import javax.swing.JFileChooser;
//import javax.swing.JLabel;
//import javax.swing.JMenu;
//import javax.swing.JMenuItem;
//import javax.swing.JPanel;
//import javax.swing.SwingConstants;
//import javax.swing.UIManager;
//import javax.swing.border.EmptyBorder;
//
///**
// *
// * @author winnie
// */
//public class DisplayPreferenceActions {
//
//    protected ArrayList<Action> actions;
//    private ResourceBundle bundle = ResourceBundle.getBundle("Bundle");
//
//    /**
//     * <p>
//     * Create DisplayPreferenceActions
//     * </p>
//     */
//    public DisplayPreferenceActions (){
//         Locale.setDefault(Locale.forLanguageTag(Andie.getLocale()));
//        actions = new ArrayList<>();
//        actions.add(new ChangeThemeAction(bundle.getString("Change Theme"), null, bundle.getString("Change Theme"), KeyEvent.VK_T));
//    }
//
//    /**
//     * <p>
//     * Create a menu containing the list of DisplayPreferences
//     * </p>
//     *
//     * @return The File menu UI element.
//     */
//    public JMenu createMenu() {
//        JMenu fileMenu = new JMenu(bundle.getString("Display Preferences"));
//        Font customFont = new Font("SanSerif", Font.PLAIN, 14);
//        fileMenu.setForeground(Color.WHITE); // text col
//        fileMenu.setFont(customFont);
//
//
//        for (Action action : actions) { // Create a menu item from the action
//            // Create a menu item from the action
//            fileMenu.add(new JMenuItem(action));
//        }
//
//        return fileMenu;
//    }
//
//    /**
//     * <p>
//     * Action to change light to dark etc
//     * </p>
//     *
//     * @see EditableImage#open(String)
//     */
//    public class ChangeThemeAction extends ImageAction {
//
//        /**
//         * <p>
//         * Create a new file-open action.
//         * </p>
//         *
//         * @param name The name of the action (ignored if null).
//         * @param icon An icon to use to represent the action (ignored if null).
//         * @param desc A brief description of the action (ignored if null).
//         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
//         * null).
//         */
//        ChangeThemeAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
//            super(name, icon, desc, mnemonic);
//        }
//
//        /**
//         * <p>
//         * Callback for when the file-open action is triggered.
//         * </p>
//         *
//         * <p>
//         * This method is called whenever the FileOpenAction is triggered. It
//         * prompts the user to select a file and opens it as an image.
//         * </p>
//         *
//         * @param e The event triggering this callback.
//         */
//        @Override
//        public void actionPerformed(ActionEvent e) {
//           
//            JPanel modePicker = new JPanel();
//            modePicker.setLayout(new BorderLayout());
//            
//            JButton darkMode1 = new JButton(bundle.getString("darkMode1"));
//            JButton lightMode1 = new JButton(bundle.getString("lightMode1"));
//            
//            JButton cancel = new JButton(bundle.getString("Cancel"));
//            JLabel selectColour = new JLabel(bundle.getString("Please Select Your Preferred Theme"), SwingConstants.CENTER);
//            selectColour.setFont(new Font("Arial",Font.PLAIN , 16));
//            selectColour.setBorder(new EmptyBorder(10, 20, 10, 20));
//           
//            
//            //Just for mode buttons #2
//            JPanel modeButtonFlowPan = new JPanel();
//            modeButtonFlowPan.setLayout(new FlowLayout());
//            modeButtonFlowPan.add(darkMode1);
//            modeButtonFlowPan.add(lightMode1);
//            
//            //Add to main mode panel
//            modePicker.add(selectColour, BorderLayout.NORTH);
//            modePicker.add(modeButtonFlowPan, BorderLayout.CENTER);
//            modePicker.add(cancel, BorderLayout.SOUTH);
//           
//            
//            JDialog popUp = new JDialog();
//
//                    
//    ActionListener buttonClickListener = new ActionListener(){     
//        
//    @Override
//     public void actionPerformed(ActionEvent event) {
//
//    if (event.getSource() == darkMode1) {
//        ThemeChange.switchThemeModes("dark");
//    }else if (event.getSource() == lightMode1) {
//         ThemeChange.switchThemeModes("light");
//    } else if (event.getSource() == cancel){
//       popUp.dispose();
//    }
//    popUp.dispose();
//     }
//    };
//    //---------------------------------------------------------------
//    darkMode1.addActionListener(buttonClickListener);
//    lightMode1.addActionListener(buttonClickListener);
//    cancel.addActionListener(buttonClickListener);
//
// 
//    popUp.setModal(true);
//    popUp.getContentPane().add(modePicker);
//    popUp.pack();
//    popUp.setLocationRelativeTo(null); // Center the dialog
//    popUp.setVisible(true);
//        }
//            
//        }
//            
//              //
//
//
//    }
//    
