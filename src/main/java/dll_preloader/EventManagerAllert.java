package dll_preloader;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Properties;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class EventManagerAllert  extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Properties properties = new Properties();

    static {
        try (FileInputStream input =
                new FileInputStream("config"+File.separator+"eventConfig.xml")) {

            properties.loadFromXML(input);

        } catch (IOException e) {
            System.err.println("Configuration not found" + e.getMessage());
        }
    }
    public void startEventCheck() {
    	if(isEventActive()) {
    		startEventPane();
    	}
    }
    public void startEventPane() {
		setTitle("Notification");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 700);
        setResizable(false);
        setAlwaysOnTop(true);

        // Center window on screen
        setLocationRelativeTo(null);

        // Main panel
        JPanel contentPane = new JPanel(new BorderLayout(15, 15));
        contentPane.setBackground(new Color(245, 247, 250));
        contentPane.setBorder(new EmptyBorder(30, 40, 30, 40));

        setContentPane(contentPane);

        JPanel messagePanel = new JPanel();
        messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
        messagePanel.setBackground(Color.WHITE);
        messagePanel.setBorder(new EmptyBorder(35, 40, 35, 40));

        // Title
        String title = properties.getProperty("event.title");
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(40, 55, 75));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Message
        String message = properties.getProperty("event.message");

        JLabel messageLabel = new JLabel("<html><div style='text-align:left;'>"
        + message
        + "</div></html>");
		messageLabel.setOpaque(false);
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        messageLabel.setForeground(new Color(90, 100, 115));
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messageLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        // Button
        JButton closeButton = new JButton("Close");
        closeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeButton.addActionListener(e -> dispose());

        // Add components
        messagePanel.add(titleLabel);
        messagePanel.add(Box.createVerticalStrut(25));
        messagePanel.add(messageLabel);
        messagePanel.add(Box.createVerticalStrut(30));
        messagePanel.add(closeButton);

        contentPane.add(messagePanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static boolean isEventActive() {

        boolean enabled = Boolean.parseBoolean(
                properties.getProperty("event.enabled", "false"));


        if (!enabled) {
            return false;
        }

        LocalDateTime start = LocalDateTime.parse(
                properties.getProperty("event.start"));

        LocalDateTime end = LocalDateTime.parse(
                properties.getProperty("event.end"));

        LocalDateTime today = LocalDateTime.now();

        return !today.isBefore(start) && !today.isAfter(end);
    }

}
