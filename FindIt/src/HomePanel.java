import java.awt.*;
import javax.swing.*;

public class HomePanel extends JPanel {
    public HomePanel(MainFrame frame) {
        setLayout(new GridBagLayout()); // keeps the menu centred

        JPanel menu = new JPanel(new GridLayout(5, 1, 0, 15));
        JLabel header = new JLabel("Lost and Found System", SwingConstants.CENTER);
        header.setFont(header.getFont().deriveFont(Font.BOLD, 28f));
        menu.add(header);

        menu.add(button("Report Found Item", () -> frame.showPage(MainFrame.REPORT_FOUND)));
        menu.add(button("Report Lost Item", () -> frame.showPage(MainFrame.REPORT_LOST)));
        menu.add(button("View All Reported Items", () -> frame.showPage(MainFrame.ITEMS)));
        menu.add(button("Administrator Login", () -> {
            if (Session.isAdmin()) {
                frame.showPage(MainFrame.ITEMS); // already logged in
            } else {
                LoginFrame.open(frame, () -> frame.showPage(MainFrame.ITEMS));
            }
        }));
        add(menu);
    }

    private JButton button(String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        return button;
    }
}
