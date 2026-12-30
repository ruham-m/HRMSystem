package hrm.ui;

import hrm.model.persons.Employee;
import hrm.service.EmployeeService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LeavePanel extends JPanel {

    private final EmployeeService service = new EmployeeService();

    private final JTable table;
    private final DefaultTableModel model;

    public LeavePanel() {
        setLayout(new BorderLayout());
        setBackground(UI.CREAM);
        setBorder(new EmptyBorder(10, 12, 10, 12));

        add(UI.headerLabel("Annual leave management"), BorderLayout.NORTH);

        model = new DefaultTableModel(
                new Object[]{"ID","Name","Role","Annual","Taken","Remaining"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = UI.stripedTable();
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton take    = new JButton("Take leave", IconFactory.leaf(16));
        JButton reset   = new JButton("Reset taken", IconFactory.refresh(16));
        JButton refresh = new JButton("Refresh", IconFactory.refresh(16));
        UI.style(take,    UI.GREEN);
        UI.style(reset,   UI.NAVY2);
        UI.style(refresh, UI.GOLD);
        take.addActionListener(e -> onTakeLeave());
        reset.addActionListener(e -> onReset());
        refresh.addActionListener(e -> reload());

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        south.setBackground(UI.CREAM);
        south.add(take); south.add(reset); south.add(refresh);
        add(south, BorderLayout.SOUTH);

        reload();
    }

    public void reload() {
        service.reload();
        model.setRowCount(0);
        for (Employee e : service.findAll()) {
            model.addRow(new Object[]{
                e.getId(), e.getFullName(), e.getRole(),
                e.getLeave().getAnnualDays(),
                e.getLeave().getTaken(),
                e.getLeave().getRemaining()
            });
        }
    }

    private Employee selected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select an employee row first.");
            return null;
        }
        int id = (Integer) model.getValueAt(row, 0);
        return service.findById(id);
    }

    private void onTakeLeave() {
        Employee e = selected();
        if (e == null) return;
        String s = JOptionPane.showInputDialog(this,
                "Days to take for " + e.getFullName()
                + "\n(Remaining: " + e.getLeave().getRemaining() + ")");
        if (s == null) return;
        try {
            int days = Integer.parseInt(s.trim());
            e.takeLeave(days);
            service.update(e);
            reload();
        } catch (NumberFormatException nf) {
            JOptionPane.showMessageDialog(this, "Enter a whole number.");
        } catch (IllegalArgumentException iae) {
            JOptionPane.showMessageDialog(this, iae.getMessage(),
                    "Cannot take leave", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void onReset() {
        Employee e = selected();
        if (e == null) return;
        e.getLeave().reset();
        service.update(e);
        reload();
    }
}
