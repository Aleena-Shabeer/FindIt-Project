import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.*;

// Parent class of the two report forms. The subclasses fill in what differs.
public abstract class ReportPanel extends JPanel {
    private final MainFrame frame;
    private final JTextField nameField = new JTextField(25);
    private final JTextField categoryField = new JTextField(25);
    private final JTextArea descriptionArea = new JTextArea(4, 25);
    private final JTextField locationField = new JTextField(25);
    private final JTextField dateField = new JTextField(LocalDate.now().toString(), 25);
    private final JTextField personField = new JTextField(25);
    private final JTextField contactField = new JTextField(25);
    private int row = 0;

    protected ReportPanel(MainFrame frame, String title, String locationLabel,
                          String dateLabel, String personLabel) {
        this.frame = frame;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel(title, SwingConstants.CENTER);
        header.setFont(header.getFont().deriveFont(Font.BOLD, 22f));
        add(header, BorderLayout.NORTH);

        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        JPanel form = new JPanel(new GridBagLayout());
        addRow(form, "Item Name*", nameField);
        addRow(form, "Category*", categoryField);
        addRow(form, "Description", new JScrollPane(descriptionArea));
        addRow(form, locationLabel + "*", locationField);
        addRow(form, dateLabel + "* (YYYY-MM-DD)", dateField);
        addRow(form, personLabel + "*", personField);
        addRow(form, "Contact Info*", contactField);
        add(form, BorderLayout.CENTER);

        JButton back = new JButton("Back");
        back.addActionListener(e -> frame.showPage(MainFrame.HOME));
        JButton submit = new JButton("Submit");
        submit.addActionListener(e -> submit());

        JPanel buttons = new JPanel();
        buttons.add(back);
        buttons.add(submit);
        add(buttons, BorderLayout.SOUTH);
    }

    private void addRow(JPanel form, String label, JComponent field) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row++;
        c.insets = new Insets(4, 5, 4, 5);
        c.anchor = GridBagConstraints.WEST;
        form.add(new JLabel(label), c); // column 0
        c.gridx = 1;
        form.add(field, c);             // column 1
    }

    private void submit() {
        try {
            LocalDate date = LocalDate.parse(dateField.getText().trim());
            if (date.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Date cannot be in the future.");
            }
            Item item = createItem(
                    read(nameField, "Item Name", 100),
                    read(categoryField, "Category", 50),
                    descriptionArea.getText().trim(),
                    read(contactField, "Contact Info", 100),
                    read(locationField, "Location", 150),
                    date,
                    read(personField, "Your name", 100));

            String reportId = save(item);
            JOptionPane.showMessageDialog(frame, "Report saved. Your Report ID is " + reportId);
            frame.showPage(MainFrame.HOME);
        } catch (DateTimeParseException e) {
            warn("Enter the date as YYYY-MM-DD.");
        } catch (IllegalArgumentException e) {
            warn(e.getMessage());
        } catch (SQLException e) {
            warn("Database error: " + e.getMessage());
        }
    }

    // Reads a required field and checks it fits in the database column
    private String read(JTextField field, String label, int max) {
        String text = field.getText().trim();
        if (text.isEmpty() || text.length() > max) {
            throw new IllegalArgumentException(
                    label + " is required (maximum " + max + " characters).");
        }
        return text;
    }

    private void warn(String message) {
        JOptionPane.showMessageDialog(frame, message, "Cannot Submit", JOptionPane.WARNING_MESSAGE);
    }

    // Runs the INSERT and returns the generated item_id
    protected int insert(String sql, Object... values) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            for (int i = 0; i < values.length; i++) {
                ps.setObject(i + 1, values[i]);
            }
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                keys.next();
                return keys.getInt(1);
            }
        }
    }

    protected abstract Item createItem(String name, String category, String description,
                                       String contact, String location, LocalDate date, String person);

    // Saves the item and returns its Report ID, for example L-3 or F-7
    protected abstract String save(Item item) throws SQLException;
}
