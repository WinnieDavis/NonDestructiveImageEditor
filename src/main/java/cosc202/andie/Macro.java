/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import static cosc202.andie.Andie.imagePanel;
import static cosc202.andie.ImageAction.target;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.List;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 *
 * @author winnie
 */

public class Macro implements Serializable, ImageOperation {
    private ArrayList<MacroAction> actions;
    private static final long serialVersionUID = 1L; // A fixs for the wrong serial versions ERROR!
    private String name;


    public Macro() {
        actions = new ArrayList<>();
    }

    public void addAction(MacroAction action) {
        actions.add(action);
    }
    
    
    public String getName(){   
    if (this.name == null) {
        return "Unnamed Macro";
    }
    return this.name.replace(".ops", "");
}
    public void setName(String name){   
    this.name = name;
}

    
public BufferedImage apply(BufferedImage input) {
    BufferedImage working = MacroOrganiser.copyImage(input);
    for (MacroAction action : actions) {
        working = action.apply(working); // Just apply
    }
    target.setDimensions(target.getParent().getSize());
    return working;
}



//    public BufferedImage applyWithOutOps(BufferedImage input) {
//    BufferedImage working = MacroOrganiser.copyImage(input);
//    EditableImage image = imagePanel.getImage();
//
//    for (MacroAction action : actions) {
//       // working = MacroOrganiser.copyImage(input);
//        working = action.applyNoOps(working);   // this is for local preview
//    }
//
//    return working;
//}



public void saveToFile(File file) {
    this.name = file.getName();
    
    // Ensure the parent directory exists
    File parent = file.getParentFile();
    if (parent != null && !parent.exists()) {
        parent.mkdirs();
    }

    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
        out.writeObject(this);
        System.out.println("Macro saved to: " + file.getAbsolutePath());
    } catch (IOException e) {
        e.printStackTrace();
    }
}



public static Macro loadFromFile(File file) {
    Macro loadedMacro = null;
    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
        loadedMacro = (Macro) in.readObject();

        // Fix: set name from filename if null
        if (loadedMacro.name == null) {
            String fileName = file.getName();
            if (fileName.endsWith(".ops")) {
                fileName = fileName.substring(0, fileName.length() - 4);
            }
            loadedMacro.name = fileName;
        }

    } catch (IOException | ClassNotFoundException e) {
        e.printStackTrace();
        throw new IllegalArgumentException();
    }

    return loadedMacro;
}


private BufferedImage deepCopy(BufferedImage img) {
    BufferedImage copy = new BufferedImage(img.getWidth(), img.getHeight(), img.getType());
    Graphics2D g2d = copy.createGraphics();
    g2d.drawImage(img, 0, 0, null);
    g2d.dispose();
    return copy;
}

  
}