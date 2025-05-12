package cosc202.andie;

import static cosc202.andie.Andie.imagePanel;
import cosc202.andie.Macro;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

/**
 * Organises and handles loading, saving, and previewing macros.
 *
 * Handles saved preset macros (.ops) and generates thumbnails for the GUI sidebar.
 *
 * @author Winnie
 */
public class MacroOrganiser {

    private ArrayList<Macro> savedPresets;

    public MacroOrganiser() {
        savedPresets = new ArrayList<>();
    }

    /**
     * Save a macro to a file and track it internally.
     */
    public void saveCurrentMacro(Macro macro, File file) {
        macro.saveToFile(file);
        savedPresets.add(macro);
       Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);
    }

    /**
     * Load a macro from a given file and store it.
     */
    public Macro loadMacro(File file) {
    Macro macro = Macro.loadFromFile(file);
    if (macro != null) {
        if (macro.getName() == null || macro.getName().equals("Unnamed Macro")) {
            String name = file.getName().replace(".ops", "");
            macro.setName(name);
        }
        savedPresets.add(macro);
    }
Andie.refreshPresetThumbnails(Andie.presetPanelMiniIms);

    return macro;
}


    /**
     * Load all macros from a folder, filtering for .ops files only.
     */
    public void loadAllMacrosFromFolder(File folder) {
        savedPresets.clear(); // prevent duplicates on reloading

        File[] macroFiles = folder.listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                return name.toLowerCase().endsWith(".ops");
            }
        });

        if (macroFiles != null) {
            for (File file : macroFiles) {
                Macro macro = Macro.loadFromFile(file);
                if (macro != null) {
                    savedPresets.add(macro);
                }
            }
        }

    }

    /**
     * Create icon previews by applying macros to a given image and resizing.
     * @param startImage
     */
public Map<String, ImageIcon> makePresetPreviews(BufferedImage startImage) {
    Map<String, ImageIcon> previews = new LinkedHashMap<>();

    if (startImage == null) {
        System.err.println("No image loaded, cannot generate previews.");
        return previews;
    }

    if (savedPresets == null || savedPresets.isEmpty()) {
        System.err.println("No saved presets found.");
        return previews;
    }

    for (Macro macro : savedPresets) {
        BufferedImage freshCopy = EditableImage.deepCopy(startImage); // ✅ critical
    

        if (freshCopy != null || freshCopy == null) {
            BufferedImage macroResult = macro.applyAll(freshCopy);// make sure every macro gets a fresh copy

            if (macroResult != null) {
                int targetWidth = 100;
                double aspect = (double) macroResult.getWidth() / macroResult.getHeight();
                int targetHeight = (int) (targetWidth / aspect);

                BufferedImage resized = resizeImage(macroResult, targetWidth, targetHeight);
                previews.put(macro.getName(), new ImageIcon(resized));
            } else {
                System.err.println("Macro result is null for macro: " + macro.getName());
            }
        } else {
            System.err.println("Could not copy start image for macro: " + macro.getName());
        }
    }

    System.out.println("Generated " + previews.size() + " previews.");
    return previews;
}






    /**
     * Return the list of currently loaded macro presets.
     */

    /**
     * Return the list of currently loaded macro presets.
     */
    public ArrayList<Macro> getMacroList() {
        return savedPresets;
    }

    /**
     * Create a deep copy of an image.
     */
    public static BufferedImage copyImage(BufferedImage img) {
    if (img == null) {
        System.err.println("Warning: Tried to copy a null image. Skipping.");
        return null;
    }

    BufferedImage copy = new BufferedImage(img.getWidth(), img.getHeight(), img.getType());
    Graphics g = copy.getGraphics();
    g.drawImage(img, 0, 0, null);
    g.dispose();
    return copy;
}


    /**
     * Resize a BufferedImage to given dimensions.
     */
    private BufferedImage resizeImage(BufferedImage originalImage, int width, int height) {
        Image tmp = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        BufferedImage resized = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = resized.createGraphics();
        g2d.drawImage(tmp, 0, 0, null);
        g2d.dispose();
        return resized;
    }
}
