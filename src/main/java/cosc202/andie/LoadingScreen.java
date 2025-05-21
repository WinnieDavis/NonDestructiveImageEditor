package cosc202.andie;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ResourceBundle;
import java.io.IOException;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.util.ResourceBundle;

//animated!!
public class LoadingScreen {
    private static final ResourceBundle bundle = ResourceBundle.getBundle("Bundle");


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
        JLabel title = new JLabel(bundle.getString("Loading ANDIE..."));
        title.setFont(new Font("SansSerif", Font.BOLD, 22));

        // progress bar make
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        JProgressBar progressBar = new JProgressBar();

        // progress bar
        progressBar.setIndeterminate(true);
        progressBar.setBorderPainted(false);
        progressBar.setStringPainted(true);
        progressBar.setString("✦ . 　⁺ 　 . ✦ . 　⁺ 　 . ✦ . 　⁺ 　 . ✦ . 　⁺ 　 . ✦ . 　⁺ 　 . ✦");
        progressBar.setForeground(new Color(0, 200, 255));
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
        
//        while (prog<101){
//             Thread.sleep(50);
//            progressBar.setString(prog +"%");
//             prog++;
//        }

        // close after delay ---> thi is set to slightly more than the thread delay 
        new Timer(2000, e -> {
            popUpBox.setVisible(false);
            popUpBox.dispose();
            // Show main app here
        }).start();
    }
}
