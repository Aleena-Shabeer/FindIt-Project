
import javax.swing.*;
import java.awt.*;

public class AdminControls extends JPanel {

    private JButton loginBtn = new JButton("Admin Login");
    private JButton removeBtn = new JButton("Remove Item");
    private JButton logoutBtn = new JButton("Logout");

    private Frame parent;
    private Runnable onChange;

    public AdminControls(Frame parent, Runnable onChange) {

        this.parent = parent;
        this.onChange = onChange;

        add(loginBtn);
        add(removeBtn);
        add(logoutBtn);

        // Open the login window
        loginBtn.addActionListener(e -> {
            LoginFrame.open(parent, () -> {
                refresh();
            });
        });

        // Remove an item
        removeBtn.addActionListener(e -> {
            if (Session.isAdmin()) {
                askAndRemove();
            }
        });

        // Logout
        logoutBtn.addActionListener(e -> {
            Session.logout();

            JOptionPane.showMessageDialog(parent, "Logged out.");

            refresh();
        });

        refresh();
    }

    private void askAndRemove() {

        String input = JOptionPane.showInputDialog(
            parent,
            "Enter Report ID (e.g. L-3 or F-7):"
        );

        if (input == null) {
            return;
        }

        try {
            boolean deleted = new ItemAdminDAO().deleteReport(input);

            if (deleted) {
                JOptionPane.showMessageDialog(parent,
                    "Report removed successfully.");

                if (onChange != null) {
                    onChange.run();
                }

            } else {
                JOptionPane.showMessageDialog(parent,
                    "No report found with that ID.");
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(parent,
                ex.getMessage(),
                "Cannot Remove",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    // Update button visibility
    public void refresh() {

        boolean admin = Session.isAdmin();

        loginBtn.setVisible(!admin);
        removeBtn.setVisible(admin);
        logoutBtn.setVisible(admin);

        revalidate();
        repaint();
    }
}
