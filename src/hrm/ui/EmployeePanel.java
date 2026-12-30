package hrm.ui;

import hrm.model.AnnualLeave;
import hrm.model.Gender;
import hrm.model.Salary;
import hrm.model.persons.Employee;
import hrm.model.persons.EmployeeFactory;
import hrm.service.EmployeeService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class EmployeePanel extends JPanel {

    private final EmployeeService service = new EmployeeService();

    private final JTable table;
    private final DefaultTableModel tableModel;

    private final JTextField idField        = new JTextField(6);
    private final JComboBox<String> roleBox = new JComboBox<>(EmployeeFactory.ROLES);
    private final JTextField nameField      = new JTextField(20);
    private final JTextField dobField       = new JTextField(10);   // yyyy-MM-dd
    private final JComboBox<Gender> genderBox = new JComboBox<>(Gender.values());
    private final JTextField eduField       = new JTextField(20);
    private final JTextField expField       = new JTextField(4);
    private final JTextField hireField      = new JTextField(10);
    private final JTextField posField       = new JTextField(20);
    private final JTextField grossField     = new JTextField(8);
    private final JTextField allowField     = new JTextField(8);
    private final JTextField leaveDaysField = new JTextField(4);
    private final JTextField leaveTakenField= new JTextField(4);

    public EmployeePanel() {
        setLayout(new BorderLayout());
        setBackground(UI.CREAM);
        setBorder(new EmptyBorder(10, 12, 10, 12));

        add(UI.headerLabel("Employees"), BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Role", "Name", "Age", "Gender", "Position", "Gross"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = UI.stripedTable();
        table.setModel(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) onRowSelected();
        });

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(table), buildForm());
        split.setDividerLocation(260);
        split.setResizeWeight(0.45);
        split.setBorder(null);
        add(split, BorderLayout.CENTER);

        reload();
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UI.CREAM);
        form.setBorder(new TitledBorder(BorderFactory.createLineBorder(UI.NAVY, 1),
                " Employee details ", TitledBorder.LEFT, TitledBorder.TOP,
                form.getFont().deriveFont(Font.BOLD), UI.NAVY));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;
        c.fill   = GridBagConstraints.HORIZONTAL;

        int row = 0;
        cell(form, c, 0, row, UI.boldLabel("ID:"));
        cell(form, c, 1, row, idField);
        idField.setEditable(false);
        cell(form, c, 2, row, UI.boldLabel("Role:"));
        cell(form, c, 3, row, roleBox);
        row++;

        cell(form, c, 0, row, UI.boldLabel("Full name:"));
        c.gridx = 1; c.gridwidth = 3; form.add(nameField, c); c.gridwidth = 1;
        row++;

        cell(form, c, 0, row, UI.boldLabel("DOB (yyyy-mm-dd):"));
        cell(form, c, 1, row, dobField);
        cell(form, c, 2, row, UI.boldLabel("Gender:"));
        cell(form, c, 3, row, genderBox);
        row++;

        cell(form, c, 0, row, UI.boldLabel("Education:"));
        c.gridx = 1; c.gridwidth = 3; form.add(eduField, c); c.gridwidth = 1;
        row++;

        cell(form, c, 0, row, UI.boldLabel("Experience (yrs):"));
        cell(form, c, 1, row, expField);
        cell(form, c, 2, row, UI.boldLabel("Hire date (yyyy-mm-dd):"));
        cell(form, c, 3, row, hireField);
        row++;

        cell(form, c, 0, row, UI.boldLabel("Position title:"));
        c.gridx = 1; c.gridwidth = 3; form.add(posField, c); c.gridwidth = 1;
        row++;

        cell(form, c, 0, row, UI.boldLabel("Gross salary:"));
        cell(form, c, 1, row, grossField);
        cell(form, c, 2, row, UI.boldLabel("Allowance:"));
        cell(form, c, 3, row, allowField);
        row++;

        cell(form, c, 0, row, UI.boldLabel("Annual leave days:"));
        cell(form, c, 1, row, leaveDaysField);
        cell(form, c, 2, row, UI.boldLabel("Leave taken:"));
        cell(form, c, 3, row, leaveTakenField);
        row++;

        JButton newBtn   = new JButton("New",     IconFactory.plus(16));
        JButton saveBtn  = new JButton("Save",    IconFactory.save(16));
        JButton delBtn   = new JButton("Delete",  IconFactory.trash(16));
        JButton refrBtn  = new JButton("Refresh", IconFactory.refresh(16));
        UI.style(newBtn,   UI.GREEN);
        UI.style(saveBtn,  UI.NAVY2);
        UI.style(delBtn,   UI.RED);
        UI.style(refrBtn,  UI.GOLD);
        newBtn.addActionListener(e -> onNew());
        saveBtn.addActionListener(e -> onSave());
        delBtn.addActionListener(e -> onDelete());
        refrBtn.addActionListener(e -> reload());

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        btnRow.setBackground(UI.CREAM);
        btnRow.add(newBtn); btnRow.add(saveBtn);
        btnRow.add(delBtn); btnRow.add(refrBtn);

        c.gridx = 0; c.gridy = row; c.gridwidth = 4; c.fill = GridBagConstraints.NONE;
        form.add(btnRow, c);

        return form;
    }

    private void cell(JPanel f, GridBagConstraints c, int x, int y, JComponent comp) {
        c.gridx = x; c.gridy = y; c.gridwidth = 1;
        f.add(comp, c);
    }

    public void reload() {
        service.reload();
        tableModel.setRowCount(0);
        for (Employee e : service.findAll()) {
            tableModel.addRow(new Object[]{
                e.getId(), e.getRole(), e.getFullName(),
                e.getAge(), e.getGender(),
                e.getPositionTitle(),
                String.format("%.2f", e.getSalary().getGross())
            });
        }
        onNew();
    }

    private void onRowSelected() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        int id = (Integer) tableModel.getValueAt(row, 0);
        Employee e = service.findById(id);
        if (e == null) return;
        idField.setText(String.valueOf(e.getId()));
        roleBox.setSelectedItem(e.getRole());
        nameField.setText(e.getFullName());
        dobField.setText(e.getDateOfBirth() == null ? "" : e.getDateOfBirth().toString());
        genderBox.setSelectedItem(e.getGender() == null ? Gender.OTHER : e.getGender());
        eduField.setText(e.getEducation());
        expField.setText(String.valueOf(e.getExperienceYears()));
        hireField.setText(e.getHireDate() == null ? "" : e.getHireDate().toString());
        posField.setText(e.getPositionTitle());
        grossField.setText(String.valueOf(e.getSalary().getGross()));
        allowField.setText(String.valueOf(e.getSalary().getAllowance()));
        leaveDaysField.setText(String.valueOf(e.getLeave().getAnnualDays()));
        leaveTakenField.setText(String.valueOf(e.getLeave().getTaken()));
    }

    private void onNew() {
        table.clearSelection();
        idField.setText("");
        roleBox.setSelectedIndex(0);
        nameField.setText("");
        dobField.setText("");
        genderBox.setSelectedItem(Gender.OTHER);
        eduField.setText("");
        expField.setText("0");
        hireField.setText(LocalDate.now().toString());
        posField.setText("");
        grossField.setText("0");
        allowField.setText("0");
        leaveDaysField.setText("20");
        leaveTakenField.setText("0");
    }

    private void onSave() {
        try {
            int id = idField.getText().trim().isEmpty() ? 0 : Integer.parseInt(idField.getText().trim());
            String role = (String) roleBox.getSelectedItem();
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Full name is required.",
                        "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
            LocalDate dob = parseDate(dobField.getText());
            Gender gender = (Gender) genderBox.getSelectedItem();
            String edu  = eduField.getText().trim();
            int exp     = parseInt(expField.getText(), 0);
            LocalDate hire = parseDate(hireField.getText());
            String pos     = posField.getText().trim();
            double gross   = parseDouble(grossField.getText(), 0);
            double allow   = parseDouble(allowField.getText(), 0);
            int annual     = parseInt(leaveDaysField.getText(), 20);
            int taken      = parseInt(leaveTakenField.getText(), 0);

            Salary sal = new Salary(gross, allow);
            AnnualLeave lv = new AnnualLeave(annual, taken);
            Employee e = EmployeeFactory.create(role, id, name, dob, gender,
                    edu, exp, hire, pos, sal, lv);

            if (id == 0 || service.findById(id) == null) {
                service.insert(e);
                JOptionPane.showMessageDialog(this, "Employee added (id=" + e.getId() + ").");
            } else {
                service.update(e);
                JOptionPane.showMessageDialog(this, "Employee updated.");
            }
            reload();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Save failed: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDelete() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select an employee row first.");
            return;
        }
        int id = (Integer) tableModel.getValueAt(row, 0);
        int ok = JOptionPane.showConfirmDialog(this,
                "Delete employee id " + id + "?", "Confirm",
                JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            service.delete(id);
            reload();
        }
    }

    private LocalDate parseDate(String s) {
        s = s.trim();
        if (s.isEmpty()) return null;
        try { return LocalDate.parse(s); }
        catch (Exception e) {
            throw new IllegalArgumentException("Bad date \"" + s + "\". Use yyyy-mm-dd.");
        }
    }
    private int parseInt(String s, int dft) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return dft; }
    }
    private double parseDouble(String s, double dft) {
        try { return Double.parseDouble(s.trim()); } catch (Exception e) { return dft; }
    }
}
