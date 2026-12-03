import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;

// Page 3: Administrator Login, as its own window (JFrame).
public class LoginFrame extends JFrame {
    private static LoginFrame current; // stops two login windows opening at once

    private final Frame owner;          // the main window (can be null)
    private final Runnable onSuccess;   // code to run after a successful login (can be null)

    private final JTextField userField = new JTextField(15);
    private final JPasswordField passField = new JPasswordField(15);

    // Opens the login window.
    // owner     = the main window, which is disabled until this one closes
    // onSuccess = what to do after a successful login (or null for nothing)
    public static void open(Frame owner, Runnable onSuccess) {
        if (current != null) {
            current.toFront();
            return;
        }
        current = new LoginFrame(owner, onSuccess);
        current.setVisible(true);
    }

    private LoginFrame(Frame owner, Runnable onSuccess) {
        super("Administrator Login");
        this.owner = owner;
        this.onSuccess = onSuccess;

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Administrator Login", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2, 2, 5, 8));
        form.add(new JLabel("Username:"));
        form.add(userField);
        form.add(new JLabel("Password:"));
        form.add(passField);
        add(form, BorderLayout.CENTER);

        JButton submitBtn = new JButton("Submit");
        JButton cancelBtn = new JButton("Cancel");
        JPanel buttons = new JPanel();
        buttons.add(submitBtn);
        buttons.add(cancelBtn);
        add(buttons, BorderLayout.SOUTH);

        submitBtn.addActionListener(e -> attemptLogin());
        passField.addActionListener(e -> attemptLogin()); // Enter key submits
        cancelBtn.addActionListener(e -> close());

        // closing with the X button goes through close() too
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) { close(); }
        });

        ((JComponent) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20));
        getRootPane().setDefaultButton(submitBtn);
        pack();
        setLocationRelativeTo(owner);

        if (owner != null) owner.setEnabled(false); // behaves like a pop-up
    }

    private void attemptLogin() {
        String user = userField.getText().trim();
        String pass = new String(passField.getPassword());

        try {
            String role = new UserDAO().authenticate(user, pass);
            Session.login(user, role);
            JOptionPane.showMessageDialog(this, "Successful Login");
            close();
            if (onSuccess != null) onSuccess.run();
        } catch (InvalidLoginException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Login failed", JOptionPane.ERROR_MESSAGE);
            passField.setText("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void close() {
        if (owner != null) {
            owner.setEnabled(true);
            owner.toFront();
        }
        current = null;
        dispose();
    }
}
