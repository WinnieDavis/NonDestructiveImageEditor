package cosc202.andie;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

//animated!!
public class LoadingScreen {
    private static JWindow popUpBox;

    public static void showLoadingScreen() {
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
        progressBar.setIndeterminate(true);
        progressBar.setBorderPainted(false);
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
        
        //fade timer
        //10s works
        // progress par works with opacit
        Timer fadeIn = new Timer(10, null);
        fadeIn.addActionListener(new AbstractAction() {
            float opacity = 0f;
            @Override
            public void actionPerformed(ActionEvent e) {
                opacity += 0.05f;
                if (opacity >= 1f) {
                    opacity = 1f;
                    fadeIn.stop();
                }
                popUpBox.setOpacity(opacity);
            }
        });

        popUpBox.setOpacity(0f);
        popUpBox.setVisible(true);
        fadeIn.start();

        // Close after delay (simulate loading)
        new Timer(4000, e -> {
            popUpBox.setVisible(false);
            popUpBox.dispose();
            // Show main app here
        }).start();
    }
}
