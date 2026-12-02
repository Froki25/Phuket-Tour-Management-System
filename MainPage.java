import javax.swing.*;
import java.awt.*;

/** Starting page for the Phuket Tour Management System. */
public class MainPage extends JFrame {
    public MainPage() {
        super("Phuket Tour Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 300);
        setLocationRelativeTo(null);

        JLabel heading = new JLabel("Phuket Tour Management System", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 18));

        JButton entryButton = new JButton("Add New Tour");
        JButton searchButton = new JButton("Search Tours");
        JButton exitButton = new JButton("Exit");

        entryButton.addActionListener(e -> new EntryPage());
        searchButton.addActionListener(e -> new SearchPage());
        exitButton.addActionListener(e -> {
            int answer = JOptionPane.showConfirmDialog(this,
                    "Do you want to close the application?", "Confirm Exit",
                    JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        JPanel menu = new JPanel(new GridLayout(3, 1, 10, 10));
        menu.setBorder(BorderFactory.createEmptyBorder(22, 70, 22, 70));
        menu.add(entryButton);
        menu.add(searchButton);
        menu.add(exitButton);

        add(heading, BorderLayout.NORTH);
        add(menu, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainPage());
    }
}
