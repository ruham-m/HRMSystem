package hrm.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class UI {

    public static final Color NAVY  = new Color(20, 40, 80);
    public static final Color NAVY2 = new Color(40, 80, 140);
    public static final Color GOLD  = new Color(218, 165, 32);
    public static final Color CREAM = new Color(252, 248, 230);
    public static final Color STRIPE = new Color(245, 240, 225);
    public static final Color GREEN = new Color(34, 139, 34);
    public static final Color RED   = new Color(178, 34, 34);

    private UI() {}

    public static JLabel boldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(NAVY);
        l.setFont(l.getFont().deriveFont(Font.BOLD, 12f));
        return l;
    }

    public static JLabel headerLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(NAVY);
        l.setFont(l.getFont().deriveFont(Font.BOLD, 18f));
        l.setBorder(new EmptyBorder(4, 0, 10, 0));
        return l;
    }

    public static void style(JButton b, Color bg) {
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(b.getFont().deriveFont(Font.BOLD));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bg.darker(), 1),
                new EmptyBorder(5, 12, 5, 12)));
        b.setOpaque(true);
    }

    public static JPanel cream() {
        JPanel p = new JPanel();
        p.setBackground(CREAM);
        return p;
    }

    /** Returns a JTable styled with alternating stripes. */
    public static JTable stripedTable() {
        JTable t = new JTable() {
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer r, int row, int col) {
                Component c = super.prepareRenderer(r, row, col);
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : STRIPE);
                    c.setForeground(NAVY);
                }
                return c;
            }
        };
        t.setRowHeight(24);
        t.getTableHeader().setBackground(NAVY);
        t.getTableHeader().setForeground(Color.WHITE);
        t.getTableHeader().setFont(t.getFont().deriveFont(Font.BOLD));
        t.setShowGrid(true);
        t.setGridColor(new Color(220, 220, 200));
        return t;
    }
}
