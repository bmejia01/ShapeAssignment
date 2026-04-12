import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import javax.swing.*;

public class UserInterfaceApp extends JFrame {

    private final JTextArea textArea;
    private final JPanel mainPanel;
    private Color savedGreenColor;

    public UserInterfaceApp() {
        setTitle("User Interface Assignment");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(new BorderLayout());
        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 16));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        createMenu();

        add(mainPanel);
        setVisible(true);
    }

    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        JMenuItem showDateTimeItem = new JMenuItem("Show Date and Time");
        JMenuItem saveToFileItem = new JMenuItem("Save Text to log.txt");
        JMenuItem changeGreenItem = new JMenuItem("Change Background to Green Hue");
        JMenuItem exitItem = new JMenuItem("Exit");

        showDateTimeItem.addActionListener((ActionEvent e) -> showDateTime());
        saveToFileItem.addActionListener((ActionEvent e) -> saveTextToFile());
        changeGreenItem.addActionListener((ActionEvent e) -> changeBackgroundToGreen());
        exitItem.addActionListener((ActionEvent e) -> System.exit(0));

        menu.add(showDateTimeItem);
        menu.add(saveToFileItem);
        menu.add(changeGreenItem);
        menu.add(exitItem);

        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    private void showDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");
        String currentDateTime = LocalDateTime.now().format(formatter);
        textArea.setText("Current date and time: " + currentDateTime);
    }

    private void saveTextToFile() {
        try (FileWriter writer = new FileWriter("log.txt")) {
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(this, "Text saved to log.txt");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
        }
    }

    private void changeBackgroundToGreen() {
        if (savedGreenColor == null) {
            Random random = new Random();

            float greenHue = (100 + random.nextInt(41)) / 360.0f;
            float saturation = 0.55f + (random.nextFloat() * 0.35f);
            float brightness = 0.65f + (random.nextFloat() * 0.25f);

            savedGreenColor = Color.getHSBColor(greenHue, saturation, brightness);
        }

        mainPanel.setBackground(savedGreenColor);
        textArea.setBackground(savedGreenColor);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UserInterfaceApp::new);
    }
}
