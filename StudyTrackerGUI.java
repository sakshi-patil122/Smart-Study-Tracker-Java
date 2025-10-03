import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudyTrackerGUI {
    private JFrame frame;
    private JTextField subjectField, targetField, updateField, hoursField;
    private JPanel progressPanel;
    private ArrayList<Subject> subjects = new ArrayList<>();

    public StudyTrackerGUI() {
        frame = new JFrame("Smart Study Tracker");
        BackgroundPanel mainPanel = new BackgroundPanel(
                "D:\\Projects\\SmartStudyTracker\\StudyTrackerGUI\\background.jpeg");
        mainPanel.setBackground(new Color(245, 240, 255));
        mainPanel.setLayout(new FlowLayout());
        frame.setContentPane(mainPanel);
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        subjectField = new JTextField(15);
        targetField = new JTextField(5);
        updateField = new JTextField(15);
        hoursField = new JTextField(5);

        JButton addButton = new JButton("Add Subject");
        JButton updateButton = new JButton("Update Hours");
        JButton viewButton = new JButton("View Progress");

        addButton.addActionListener(e -> {
            String name = subjectField.getText().trim();
            String targetText = targetField.getText().trim();

            if (name.isEmpty() || targetText.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter both subject name and target hours.");
                return;
            }

            try {
                int target = Integer.parseInt(targetText);
                subjects.add(new Subject(name, target));
                subjectField.setText("");
                targetField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Target hours must be a valid number.");
            }
        });

        updateButton.addActionListener(e -> {
            String name = updateField.getText().trim();
            String hoursText = hoursField.getText().trim();

            if (name.isEmpty() || hoursText.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter both subject name and hours to add.");
                return;
            }

            try {
                int hours = Integer.parseInt(hoursText);
                boolean found = false;
                for (Subject s : subjects) {
                    if (s.name.equalsIgnoreCase(name)) {
                        s.addHours(hours);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    JOptionPane.showMessageDialog(frame, "Subject not found.");
                }
                updateField.setText("");
                hoursField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Hours must be a valid number.");
            }
        });

        viewButton.addActionListener(e -> {
            progressPanel.removeAll();

            for (Subject s : subjects) {
                double percent = ((double) s.completedHours / s.targetHours) * 100;

                JLabel label = new JLabel(s.name + " — " + String.format("%.2f", percent) + "% complete");
                JProgressBar bar = new JProgressBar(0, s.targetHours);
                bar.setValue(s.completedHours);
                bar.setStringPainted(true);

                JLabel quote = new JLabel(getBTSQuote(percent));
                quote.setFont(new Font("SansSerif", Font.ITALIC, 12));
                quote.setForeground(new Color(102, 0, 153));

                progressPanel.add(label);
                progressPanel.add(bar);
                progressPanel.add(quote);
                progressPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            }

            progressPanel.revalidate();
            progressPanel.repaint();
        });

        mainPanel.add(new JLabel("Subject Name:"));
        mainPanel.add(subjectField);
        mainPanel.add(new JLabel("Target Hours:"));
        mainPanel.add(targetField);
        mainPanel.add(addButton);

        mainPanel.add(new JLabel("Update Subject:"));
        mainPanel.add(updateField);
        mainPanel.add(new JLabel("Hours to Add:"));
        mainPanel.add(hoursField);
        mainPanel.add(updateButton);

        mainPanel.add(viewButton);

        progressPanel = new JPanel();
        progressPanel.setLayout(new BoxLayout(progressPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(progressPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 50)));
        scrollPane.setPreferredSize(new Dimension(800, 400));
        mainPanel.add(scrollPane);

        frame.setVisible(true);
    }

    private String getBTSQuote(double percent) {
        if (percent >= 100) {
            return "BTS says: 'You've worked hard. You deserve to be happy.'";
        } else if (percent >= 75) {
            return "BTS says: 'Go your own way, even if you live a day.'";
        } else if (percent >= 50) {
            return "BTS says: 'Don't be afraid, don't worry. The end and the beginning are connected.'";
        } else if (percent >= 25) {
            return "BTS says: 'Effort makes you. You will regret someday if you don't do your best now.'";
        } else {
            return "BTS says: 'Believe in yourself and keep going.'";
        }
    }

    public static void main(String[] args) {
        SplashScreen splash = new SplashScreen();
        splash.showSplash();
        new StudyTrackerGUI();
    }
}