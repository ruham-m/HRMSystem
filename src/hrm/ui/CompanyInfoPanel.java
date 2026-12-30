package hrm.ui;

import hrm.model.Company;
import hrm.service.CompanyService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class CompanyInfoPanel extends JPanel {

    private final CompanyService service = new CompanyService();

    private final JTextField nameField   = new JTextField(30);
    private final JTextArea  visionArea  = textArea();
    private final JTextArea  missionArea = textArea();
    private final JTextArea  objArea     = textArea();
    private final JTextArea  valuesArea  = textArea();
    private final JTextField mottoField  = new JTextField(30);

    public CompanyInfoPanel() {
        setLayout(new BorderLayout());
        setBackground(UI.CREAM);
        setBorder(new EmptyBorder(15, 25, 15, 25));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UI.CREAM);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1;
        c.anchor = GridBagConstraints.NORTHWEST;

        int row = 0;
        addRow(form, c, row++, "Company name:",       wrap(nameField),  false);
        addRow(form, c, row++, "Vision:",             wrap(visionArea), true);
        addRow(form, c, row++, "Mission:",            wrap(missionArea), true);
        addRow(form, c, row++, "Objectives:",         wrap(objArea),    true);
        addRow(form, c, row++, "Values:",             wrap(valuesArea), true);
        addRow(form, c, row++, "Motto:",              wrap(mottoField), false);

        add(UI.headerLabel("Company information"), BorderLayout.NORTH);
        add(new JScrollPane(form), BorderLayout.CENTER);

        JButton save = new JButton("Save", IconFactory.save(16));
        UI.style(save, UI.NAVY2);
        save.addActionListener(e -> onSave());
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.setBackground(UI.CREAM);
        south.add(save);
        add(south, BorderLayout.SOUTH);

        load();
    }

    private void addRow(JPanel form, GridBagConstraints c, int row, String label,
                        JComponent comp, boolean stretchVert) {
        c.gridx = 0; c.gridy = row; c.weighty = 0;
        c.gridwidth = 1;
        form.add(UI.boldLabel(label), c);
        c.gridx = 1; c.weighty = stretchVert ? 1 : 0;
        form.add(comp, c);
    }

    private static JTextArea textArea() {
        JTextArea a = new JTextArea(3, 30);
        a.setLineWrap(true);
        a.setWrapStyleWord(true);
        a.setBackground(Color.WHITE);
        return a;
    }

    private static JScrollPane wrap(JComponent c) {
        JScrollPane sp = new JScrollPane(c);
        sp.setBorder(BorderFactory.createLineBorder(new Color(200, 195, 170)));
        return sp;
    }

    public void load() {
        Company c = service.load();
        nameField.setText(c.getName());
        visionArea.setText(c.getVision());
        missionArea.setText(c.getMission());
        objArea.setText(c.getObjectives());
        valuesArea.setText(c.getValues());
        mottoField.setText(c.getMotto());
    }

    private void onSave() {
        Company c = new Company();
        c.setName(nameField.getText().trim());
        c.setVision(visionArea.getText().trim());
        c.setMission(missionArea.getText().trim());
        c.setObjectives(objArea.getText().trim());
        c.setValues(valuesArea.getText().trim());
        c.setMotto(mottoField.getText().trim());
        service.save(c);
        JOptionPane.showMessageDialog(this, "Company info saved.",
                "Saved", JOptionPane.INFORMATION_MESSAGE);
    }
}
