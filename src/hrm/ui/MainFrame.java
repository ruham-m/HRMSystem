package hrm.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class MainFrame extends JFrame {

    private final CardLayout cards = new CardLayout();
    private final JPanel body      = new JPanel(cards);

    private final EmployeePanel    employees = new EmployeePanel();
    private final CompanyInfoPanel company   = new CompanyInfoPanel();
    private final SalaryPanel      salaries  = new SalaryPanel();
    private final LeavePanel       leaves    = new LeavePanel();

    private final JLabel statusBar = new JLabel("  Ready.");

    public MainFrame() {
        super("ABC Corporation — HRM System");
        setIconImage(IconFactory.appIcon().getImage());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 680);
        setLocationRelativeTo(null);
        setJMenuBar(buildMenuBar());

        BannerPanel banner = new BannerPanel();
        add(banner, BorderLayout.NORTH);

        body.add(employees, "employees");
        body.add(company,   "company");
        body.add(salaries,  "salaries");
        body.add(leaves,    "leaves");
        add(body, BorderLayout.CENTER);

        statusBar.setOpaque(true);
        statusBar.setBackground(UI.NAVY);
        statusBar.setForeground(UI.GOLD);
        add(statusBar, BorderLayout.SOUTH);

        show("employees", "Employees");
    }

    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();
        bar.setBackground(UI.CREAM);

        JMenu file = new JMenu("File");
        file.setMnemonic(KeyEvent.VK_F);
        JMenuItem refresh = new JMenuItem("Refresh all", IconFactory.refresh(16));
        refresh.addActionListener(e -> { employees.reload(); salaries.reload();
                                          leaves.reload(); company.load(); });
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> System.exit(0));
        file.add(refresh); file.addSeparator(); file.add(exit);

        JMenu emp = new JMenu("Employees");
        emp.setMnemonic(KeyEvent.VK_E);
        JMenuItem empOpen = new JMenuItem("Manage employees", IconFactory.person(16));
        empOpen.addActionListener(e -> show("employees", "Employees"));
        emp.add(empOpen);

        JMenu comp = new JMenu("Company");
        comp.setMnemonic(KeyEvent.VK_C);
        JMenuItem compOpen = new JMenuItem("Company information", IconFactory.info(16));
        compOpen.addActionListener(e -> show("company", "Company information"));
        comp.add(compOpen);

        JMenu sal = new JMenu("Salary");
        sal.setMnemonic(KeyEvent.VK_S);
        JMenuItem salOpen = new JMenuItem("Salary management", IconFactory.money(16));
        salOpen.addActionListener(e -> { salaries.reload();
                                          show("salaries", "Salary management"); });
        sal.add(salOpen);

        JMenu lv = new JMenu("Leave");
        lv.setMnemonic(KeyEvent.VK_L);
        JMenuItem lvOpen = new JMenuItem("Annual leave", IconFactory.leaf(16));
        lvOpen.addActionListener(e -> { leaves.reload();
                                         show("leaves", "Annual leave"); });
        lv.add(lvOpen);

        JMenu help = new JMenu("Help");
        help.setMnemonic(KeyEvent.VK_H);
        JMenuItem about = new JMenuItem("About");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "<html><b>ABC Corporation — HRM</b><br>"
                + "Java Swing demo with OOP inheritance, packages, file-backed DB,<br>"
                + "and an event-driven UI.<br><br>Built with the System look-and-feel.</html>",
                "About", JOptionPane.INFORMATION_MESSAGE, IconFactory.building(48)));
        help.add(about);

        bar.add(file); bar.add(emp); bar.add(comp); bar.add(sal); bar.add(lv); bar.add(help);
        return bar;
    }

    private void show(String card, String label) {
        cards.show(body, card);
        statusBar.setText("  " + label);
    }
}
