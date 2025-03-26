package cosc202.andie;

import static cosc202.andie.ImageAction.target;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.StyleConstants;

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
 * @author Steven Mills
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
        Locale.setDefault(Locale.forLanguageTag(Andie.getLocale()));
        actions = new ArrayList<>();
        actions.add(new ConvertToGreyAction(bundle.getString("Greyscale"), null, bundle.getString("Convert to greyscale"), KeyEvent.VK_G));
        //actions.add(new ColourChanelCyclingAction("ColourChanelCycilng", null, "Colour Chanel Cycle", KeyEvent.VK_D));
    
        colorActions = new ArrayList<>();
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("RGB"), null, bundle.getString("RGB"), KeyEvent.VK_2));
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("GBR"), null, bundle.getString("GBR"), KeyEvent.VK_3));
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("BRG"), null, bundle.getString("GBR"), KeyEvent.VK_4));
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("RBG"), null, bundle.getString("RBG"), KeyEvent.VK_5));
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("GRB"), null, bundle.getString("GRB"), KeyEvent.VK_6));
        colorActions.add(new ColourChanelCyclingAction(bundle.getString("BGR"), null, bundle.getString("BGR"), KeyEvent.VK_7));
        actions.add(new ColourInversionAction(bundle.getString("Invert Colors"), null, bundle.getString("Invert the colors of the image"), KeyEvent.VK_I));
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
             menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.CTRL_DOWN_MASK));//
            }
            fileMenu.add(menuItem);
        }
        
        JMenu colourCycleMenu = new JMenu(bundle.getString("Colour Chanel Cycling"));
        for (Action action : colorActions) {
            JMenuItem menuItem = new JMenuItem(action);
            Integer key = (Integer) action.getValue(Action.MNEMONIC_KEY); //getting the value of the key setup above
           if (key != null && key != 0) {  // Only if a valid key is set
             menuItem.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.CTRL_DOWN_MASK));//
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
            target.getImage().apply(new ConvertToGrey());
            target.repaint();
            target.getParent().revalidate();//revalidate?
        }

    }
        public class ColourChanelCyclingAction extends ImageAction {
            private String name;

        /**
         */
        ColourChanelCyclingAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
            this.name = name;
        }
       
        /**
         */
        @Override
        public void actionPerformed(ActionEvent e) {
  
            
        
            
            
//            String [] selectedColourChannel = new String [1];
//
//            // Pop-up dialog box to ask for the radius value.
//            //SpinnerNumberModel radiusModel = new SpinnerNumberModel(1, 1, 10, 1);
//            JPanel colourChanelPickerPanel = new JPanel();
//            colourChanelPickerPanel.setLayout(new BorderLayout());
//            
//            JButton myBGRButton = new JButton("Swap red and blue");
//            JButton myGRBButton = new JButton("Swap green and red");
//            JButton myBRGButton = new JButton("Swap blue and green");
//            JButton myRBGButton = new JButton("Swap green and blue");
//            JButton myGBRButton = new JButton("Swap All");
//
//            
//            JButton cancel = new JButton("Cancel");
//            JLabel selectColour = new JLabel("Please pick your Colour", SwingConstants.CENTER);
//            selectColour.setFont(new Font("Arial",Font.PLAIN , 16));
//            selectColour.setBorder(new EmptyBorder(10, 20, 10, 20));
//            
//            //Just for RGB buttons #1
//            JPanel colourPanelCenter1 = new JPanel();
//            colourPanelCenter1.setLayout(new BorderLayout());
//            colourPanelCenter1.add(myBGRButton, BorderLayout.WEST);
//            colourPanelCenter1.add(myGRBButton, BorderLayout.CENTER);
//            colourPanelCenter1.add(myBRGButton, BorderLayout.EAST);
//            
//            //Just for RGB buttons #2
//            JPanel colourPanelCenter2 = new JPanel();
//            colourPanelCenter2.setLayout(new FlowLayout());
//            colourPanelCenter2.add(myRBGButton);
//            colourPanelCenter2.add(myGBRButton);
//            
//            //Add the prev two into a combined pannel
//            JPanel combinedcolourPanelCenter1and2 = new JPanel();
//            combinedcolourPanelCenter1and2.setLayout(new BorderLayout());
//            combinedcolourPanelCenter1and2.add(colourPanelCenter1, BorderLayout.NORTH);
//            combinedcolourPanelCenter1and2.add(colourPanelCenter2, BorderLayout.SOUTH);
//            
//            //adding all to main panel
//            colourChanelPickerPanel.add(combinedcolourPanelCenter1and2, BorderLayout.CENTER);
//            colourChanelPickerPanel.add(cancel, BorderLayout.SOUTH);
//            colourChanelPickerPanel.add(selectColour, BorderLayout.NORTH);
//            
//            JDialog popUp = new JDialog();
//
//                    
//    ActionListener buttonClickListener = new ActionListener(){     
//    //------------------------------        
//    @Override
//     public void actionPerformed(ActionEvent event) {
//
    if (name.equals("BGR")) {
        target.getImage().apply(new ColourChanelCycling("BGR"));
        target.repaint();
        target.getParent().revalidate();

    }else if (name.equals("GRB")) {
        target.getImage().apply(new ColourChanelCycling("GRB"));
        target.repaint();
        target.getParent().revalidate();
    } else if (name.equals("BRG")) {
        target.getImage().apply(new ColourChanelCycling("BRG"));
        target.repaint();
        target.getParent().revalidate();
    } else if (name.equals("RBG")) {
        target.getImage().apply(new ColourChanelCycling("RBG"));
        target.repaint();
        target.getParent().revalidate();
    } else if (name.equals("GBR")) {
        target.getImage().apply(new ColourChanelCycling("GBR"));
        target.repaint();
        target.getParent().revalidate();
    } else if (name.equals("RGB")) {
     target.getImage().apply(new ColourChanelCycling("RGB"));
     target.repaint();
     target.getParent().revalidate();

    } 
//    popUp.dispose();
//
//    }
//     //---------------------------------------------------------------
//    };
//            //---------------------------------------------------------------
//    myBGRButton.addActionListener(buttonClickListener);
//    myGRBButton.addActionListener(buttonClickListener);
//    myBRGButton.addActionListener(buttonClickListener);
//     myRBGButton.addActionListener(buttonClickListener);
//    myGBRButton.addActionListener(buttonClickListener);
//    cancel.addActionListener(buttonClickListener);
//
// 
//    popUp.setModal(true);
//    popUp.getContentPane().add(colourChanelPickerPanel);
//    popUp.pack();
//    popUp.setLocationRelativeTo(null); // Center the dialog
//    popUp.setVisible(true);



//---------------------------------------------------------------
 
}
 }
public class ColourInversionAction extends ImageAction{
    public ColourInversionAction(String name, ImageIcon icon, String desc, Integer mnemonic){
            super(name, icon, desc, mnemonic);
    }
    
    
    @Override
    public void actionPerformed(ActionEvent e) {
            // Apply the color inversion filter
            target.getImage().apply(new Image_Inversion());
            target.repaint();
            target.getParent().revalidate();
    }  
}
        
        
      
        
        
}

