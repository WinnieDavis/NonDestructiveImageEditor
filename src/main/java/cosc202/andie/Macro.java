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
 * Represents a saved macro made of a list of MacroActions
 */

public class Macro implements Serializable, ImageOperation {
    private ArrayList<MacroAction> actions;
    private static final long serialVersionUID = 1L; // A fixs for the wrong serial versions ERROR!
    private String name;

    /**
     * Creates an empty macro
     */
    public Macro() {
        actions = new ArrayList<>();
    }

    /**
     * Adds a macro action to the macro
     *
     * @param action the action to add
     */
    public void addAction(MacroAction action) {
        actions.add(action);
    }

    /**
     * Gets the macro name without file extension
     *
     * @return the macro name
     */
    public String getName() {
        if (this.name == null) {
            return "Unnamed Macro";
        }
        return this.name.replace(".ops", "");
    }

    /**
     * Sets the macro name
     *
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Applies all macro actions to an input image
     *
     * @param input the image to apply the macro to
     * @return the result image
     */
    public BufferedImage applyAll(BufferedImage input) {
        BufferedImage working = MacroOrganiser.copyImage(input);;
        for (MacroAction action : actions) {
            working = MacroOrganiser.copyImage(input);
            working = action.apply(working); // assume apply returns a new or edited image
        }

        return working;
    }

    /**
     * Saves the macro to file
     *
     * @param file the file to save to
     */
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

    /**
     * Loads a macro from a file
     *
     * @param file the file to load from
     * @return the loaded macro
     */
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
            throw new IllegalArgumentException();
        }

        return loadedMacro;
    }

}
