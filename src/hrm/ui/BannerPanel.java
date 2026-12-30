package hrm.ui;

import javax.swing.*;
import java.awt.*;

public class BannerPanel extends JPanel {

    private String title    = "ABC Corporation — HRM";
    private String subtitle = "People. Purpose. Progress.";

    public BannerPanel() {
        setPreferredSize(new Dimension(0, 70));
    }

    public void setTitle(String s)    { this.title = s;    repaint(); }
    public void setSubtitle(String s) { this.subtitle = s; repaint(); }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth(), h = getHeight();
        g2.setPaint(new GradientPaint(0, 0, UI.NAVY, w, 0, UI.NAVY2));
        g2.fillRect(0, 0, w, h);
        g2.setColor(UI.GOLD);
        g2.fillRect(0, h - 4, w, 4);
        IconFactory.building(40).paintIcon(this, g2, 16, 15);
        g2.setColor(Color.WHITE);
        g2.setFont(getFont().deriveFont(Font.BOLD, 20f));
        g2.drawString(title, 70, 30);
        g2.setColor(new Color(220, 220, 220));
        g2.setFont(getFont().deriveFont(Font.ITALIC, 12f));
        g2.drawString(subtitle, 70, 50);
        g2.dispose();
    }
}
