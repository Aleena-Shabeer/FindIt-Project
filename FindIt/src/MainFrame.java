import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.*;

// The one main window. Every page is shown inside it using showPage().
public class MainFrame extends JFrame {
    public static final String HOME = "home";
    public static final String ITEMS = "items";
    public static final String REPORT_LOST = "lost";
    public static final String REPORT_FOUND = "found";

    public MainFrame() {
        super("Lost and Found System");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        showPage(HOME);
    }

    // A fresh panel is made each time, so forms start empty and tables are up to date
    public void showPage(String page) {
        JPanel panel = switch (page) {
            case ITEMS -> itemsPage();
            case REPORT_LOST -> new ReportLostPanel(this);
            case REPORT_FOUND -> new ReportFoundPanel(this);
            default -> new HomePanel(this);
        };
        setContentPane(panel);
        revalidate();
        repaint();
    }

    // ItemsPanel with the Home and Report buttons above it
    private JPanel itemsPage() {
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.LEFT));
        nav.add(navButton("Home", HOME));
        nav.add(navButton("Report Found Item", REPORT_FOUND));
        nav.add(navButton("Report Lost Item", REPORT_LOST));

        JPanel page = new JPanel(new BorderLayout());
        page.add(nav, BorderLayout.NORTH);
        page.add(new ItemsPanel(this), BorderLayout.CENTER);
        return page;
    }

    private JButton navButton(String text, String page) {
        JButton button = new JButton(text);
        button.addActionListener(e -> showPage(page));
        return button;
    }
}
