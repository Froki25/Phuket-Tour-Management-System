import javax.swing.*;
import java.awt.*;

/** Form for adding both island and diving tour objects. */
public class EntryPage extends JFrame {
    private final JComboBox<String> typeBox = new JComboBox<>(new String[]{"Island Tour", "Diving Tour"});
    private final JTextField idField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField priceField = new JTextField();
    private final JTextField durationField = new JTextField();
    private final JTextField specialField = new JTextField();
    private final JLabel specialLabel = new JLabel("Number of islands:");
    private final JTextArea tourListArea = new JTextArea(9, 44);

    public EntryPage() {
        super("Add New Tour");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(760, 510);
        setLocationRelativeTo(null);

        JPanel form = new JPanel(new GridLayout(6, 2, 10, 8));
        form.setBorder(BorderFactory.createTitledBorder("New tour details"));
        form.add(new JLabel("Tour type:")); form.add(typeBox);
        form.add(new JLabel("Tour ID:")); form.add(idField);
        form.add(new JLabel("Tour name:")); form.add(nameField);
        form.add(new JLabel("Price (THB):")); form.add(priceField);
        form.add(new JLabel("Duration (hours):")); form.add(durationField);
        form.add(specialLabel); form.add(specialField);

        typeBox.addActionListener(e -> updateSpecialLabel());

        JButton addButton = new JButton("Add Tour");
        JButton clearButton = new JButton("Clear");
        JButton backButton = new JButton("Back to Main");
        addButton.addActionListener(e -> addTour());
        clearButton.addActionListener(e -> clearFields());
        backButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(clearButton);
        buttons.add(backButton);

        tourListArea.setEditable(false);
        tourListArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(tourListArea);
        scroll.setBorder(BorderFactory.createTitledBorder("Saved tours (shared ArrayList)"));

        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        refreshList();
        setVisible(true);
    }

    private void updateSpecialLabel() {
        boolean island = typeBox.getSelectedIndex() == 0;
        specialLabel.setText(island ? "Number of islands:" : "Maximum dive depth (m):");
        specialField.setText("");
    }

    private void addTour() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int duration = Integer.parseInt(durationField.getText().trim());
            TourInterface tour;
            if (typeBox.getSelectedIndex() == 0) {
                int islands = Integer.parseInt(specialField.getText().trim());
                tour = new IslandTour(id, name, price, duration, islands);
            } else {
                double depth = Double.parseDouble(specialField.getText().trim());
                tour = new DivingTour(id, name, price, duration, depth);
            }
            Database.addTour(tour);
            refreshList();
            clearFields();
            JOptionPane.showMessageDialog(this, "Tour added successfully.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers in price, duration and the tour-specific field.",
                    "Invalid Number", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshList() {
        tourListArea.setText("");
        if (Database.getTours().isEmpty()) {
            tourListArea.setText("No tours added yet.");
            return;
        }
        for (TourInterface tour : Database.getTours()) {
            tourListArea.append(tour.getDetails() + "\n");
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        priceField.setText("");
        durationField.setText("");
        specialField.setText("");
    }
}
