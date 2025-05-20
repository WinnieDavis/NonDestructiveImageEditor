package cosc202.andie;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

//animated!!
public class LoadingScreen {

    private static JWindow popUpBox;
    public static int prog = 0;

    public static void showLoadingScreen() throws InterruptedException {

        popUpBox = new JWindow();

        //making the style need a paint component make a graphocs 2d compnent 
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(30, 30, 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
            }
        };

        panel.setLayout(new BorderLayout()); //layout of panel
        panel.setPreferredSize(new Dimension(400, 200));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        //font
        JLabel title = new JLabel("Loading ANDIE...");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));

        // progress bar make
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        JProgressBar progressBar = new JProgressBar();

        // progress bar
        progressBar.setIndeterminate(true); //yes
        progressBar.setStringPainted(true);
        progressBar.setString("✦ . 　⁺ 　 . ✦ . 　⁺ 　 . ✦ . 　⁺ 　 . ✦ . 　⁺ 　 . ✦ . 　⁺ 　 . ✦");
        progressBar.setForeground(new Color(69, 214, 107));
        progressBar.setBackground(new Color(60, 60, 60));

        //add both to the panel
        panel.add(title, BorderLayout.NORTH);
        panel.add(progressBar, BorderLayout.SOUTH);

        //make the panel appear on the popup box
        popUpBox.getContentPane().add(panel);
        popUpBox.pack();

        // place on screen ...: could use coordinates
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screen.width - popUpBox.getWidth()) / 2;
        int y = (screen.height - popUpBox.getHeight()) / 2;
        popUpBox.setLocation(x, y);

        popUpBox.setOpacity(1);

        popUpBox.setVisible(true);
        
      
        playSound("/openSound.wav");
        // close after delay ---> thi is set to slightly more than the thread delay 
        new Timer(2000, e -> {
            popUpBox.setVisible(false);
            popUpBox.dispose();
            // Show main app here
        }).start();
    }
    
    public static void playSound(String resource){
        AudioInputStream audioIS1 = null;
        try {
            //AudioInputStream audioIS1 = new AudioInputStream(InputStream stream, AudioFormat format long length);
            URL soundFile = LoadingScreen.class.getResource(resource);
            audioIS1 = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioIS1);
            clip.start();
                   

            
        } catch (IOException ex) {
            Logger.getLogger(LoadingScreen.class.getName()).log(Level.SEVERE, null, ex);
        } catch (LineUnavailableException ex) {
            Logger.getLogger(LoadingScreen.class.getName()).log(Level.SEVERE, null, ex);
        
        } catch (UnsupportedAudioFileException ex) {
            Logger.getLogger(LoadingScreen.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                audioIS1.close();
            } catch (IOException ex) {
                Logger.getLogger(LoadingScreen.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
    }
}
