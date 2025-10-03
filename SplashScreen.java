import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JWindow {
    private JLabel label;

    public SplashScreen() {
        label = new JLabel("", SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 20));
        label.setForeground(Color.WHITE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(102, 0, 153));
        panel.setLayout(new BorderLayout());
        panel.add(label, BorderLayout.CENTER);

        getContentPane().add(panel);
        setSize(400, 200);
        setLocationRelativeTo(null);
    }

    public void showSplash() {
        setVisible(true);
        String message = "Welcome to Smart Study Tracker 💜";
        for (int i = 0; i <= message.length(); i++) {
            final String partial = message.substring(0, i);
            SwingUtilities.invokeLater(() -> label.setText(partial));
            try {
                Thread.sleep(100); // typing speed
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        try {
            Thread.sleep(1500); // pause after full message
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        setVisible(false);
    }
}