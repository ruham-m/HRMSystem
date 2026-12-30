package hrm.ui;

import hrm.model.persons.Employee;
import hrm.service.EmployeeService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SalaryPanel extends JPanel {

    private final EmployeeService service = new EmployeeService();

    private final JTable table;
    private final DefaultTableModel model;
    private final JLabel totalsLabel = new JLabel(" ");

    public SalaryPanel() {
        setLayout(new BorderLayout());
        setBackground(UI.CREAM);
        setBorder(new EmptyBorder(10, 12, 10, 12));

        add(UI.headerLabel("Salary management (gross, tax, pension, allowance, net)"),
                BorderLayout.NORTH);

        model = new DefaultTableModel(
                new Object[]{"ID","Name","Role","Gross","Tax","Pension","Allowance","Net"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = UI.stripedTable();
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton refresh = new JButton("Refresh", IconFactory.refresh(16));
        UI.style(refresh, UI.GOLD);
        refresh.addActionListener(e -> reload());

        JPanel south = new JPanel(new BorderLayout());
        south.setBackground(UI.CREAM);
        totalsLabel.setForeground(UI.NAVY);
        totalsLabel.setFont(totalsLabel.getFont().deriveFont(Font.BOLD, 13f));
        south.add(totalsLabel, BorderLayout.WEST);
        south.add(refresh, BorderLayout.EAST);
        add(south, BorderLayout.SOUTH);

        reload();
    }

    public void reload() {
        service.reload();
        model.setRowCount(0);
        double tg = 0, tt = 0, tp = 0, ta = 0, tn = 0;
        for (Employee e : service.findAll()) {
            double gross = e.getSalary().getGross();
            double tax   = e.getSalary().getTax();
            double pen   = e.getSalary().getPension();
            double net   = e.getNetSalary();       // recalculates allowance per role
            double allow = e.getSalary().getAllowance();
            model.addRow(new Object[]{
                e.getId(), e.getFullName(), e.getRole(),
                fmt(gross), fmt(tax), fmt(pen), fmt(allow), fmt(net)
            });
            tg += gross; tt += tax; tp += pen; ta += allow; tn += net;
        }
        totalsLabel.setText(String.format(
            "  Totals — Gross: %s   Tax: %s   Pension: %s   Allowance: %s   Net: %s",
            fmt(tg), fmt(tt), fmt(tp), fmt(ta), fmt(tn)));
    }

    private String fmt(double v) { return String.format("%,.2f", v); }
}
