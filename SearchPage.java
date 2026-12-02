import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/** Searches the same tours entered on the Data Entry page. */
public class SearchPage extends JFrame {
    public static final String NAME = "Tour name contains";
    public static final String PRICE = "Price at most (THB)";
    public static final String ISLANDS = "Number of islands at least";
    public static final String DEPTH = "Dive depth at least (m)";

    private final JComboBox<String> criteriaBox = new JComboBox<>(
            new String[]{NAME, PRICE, ISLANDS, DEPTH});
    private final JTextField valueField = new JTextField();
    private final JTextArea resultsArea = new JTextArea(11, 46);

    public SearchPage() {
        super("Search Tours");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(720, 390);
        setLocationRelativeTo(null);

        JPanel fields = new JPanel(new GridLayout(2, 2, 10, 10));
        fields.setBorder(BorderFactory.createEmptyBorder(12, 15, 8, 15));
        fields.add(new JLabel("Search by:")); fields.add(criteriaBox);
        fields.add(new JLabel("Search value:")); fields.add(valueField);

        JButton searchButton = new JButton("Search");
        JButton backButton = new JButton("Back to Main");
        searchButton.addActionListener(e -> searchTours());
        backButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel();
        buttons.add(searchButton);
        buttons.add(backButton);

        resultsArea.setEditable(false);
        resultsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(resultsArea);
        scroll.setBorder(BorderFactory.createTitledBorder("Search results"));

        JPanel top = new JPanel(new BorderLayout());
        top.add(fields, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        setVisible(true);
    }

    private void searchTours() {
        try {
            String criterion = (String) criteriaBox.getSelectedItem();
            List<TourInterface> results = findMatches(criterion, valueField.getText());
            resultsArea.setText("");
            if (results.isEmpty()) {
                resultsArea.setText("No matching tours found.");
            } else {
                for (TourInterface tour : results) {
                    resultsArea.append(tour.getDetails() + "\n");
                }
                resultsArea.append("\nMatches found: " + results.size());
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.",
                    "Invalid Number", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** One method supports the four criteria; it reads the same shared Database list. */
    public static List<TourInterface> findMatches(String criterion, String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter a search value.");
        }
        String value = text.trim();
        double number = 0;
        if (!NAME.equals(criterion)) {
            number = Double.parseDouble(value);
            if (Double.isNaN(number) || Double.isInfinite(number) || number <= 0) {
                throw new IllegalArgumentException("Search number must be positive.");
            }
            if (ISLANDS.equals(criterion) && number != Math.floor(number)) {
                throw new IllegalArgumentException("Number of islands must be a whole number.");
            }
        }
        List<TourInterface> matches = new ArrayList<>(); // Temporary results, NOT storage.
        for (TourInterface tour : Database.getTours()) {
            boolean found = false;
            if (NAME.equals(criterion)) {
                found = tour.getTourName().toLowerCase().contains(value.toLowerCase());
            } else if (PRICE.equals(criterion)) {
                found = tour.getPrice() <= number;
            } else if (ISLANDS.equals(criterion) && tour instanceof IslandTour) {
                found = ((IslandTour) tour).getIslandCount() >= number;
            } else if (DEPTH.equals(criterion) && tour instanceof DivingTour) {
                found = ((DivingTour) tour).getMaxDepthMeters() >= number;
            }
            if (found) {
                matches.add(tour);
            }
        }
        return matches;
    }
}
