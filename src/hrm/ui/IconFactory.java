package hrm.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public final class IconFactory {

    private IconFactory() {}

    public static ImageIcon appIcon() { return building(32); }

    public static ImageIcon building(int s) {
        BufferedImage img = new BufferedImage(s, s, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(UI.NAVY);
        g.fillRect(s/6, s/4, s*2/3, s*2/3);
        g.setColor(UI.GOLD);
        g.fillRect(s/6, s/4, s*2/3, s/12);
        g.setColor(Color.WHITE);
        int w = s/9;
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 3; col++)
                g.fillRect(s/4 + col*(w+2), s/3 + row*(w+2) + 2, w, w);
        g.dispose();
        return new ImageIcon(img);
    }

    public static ImageIcon plus(int s)   { return shape(s, UI.GREEN, '+'); }
    public static ImageIcon save(int s)   { return shape(s, UI.NAVY2, 'S'); }
    public static ImageIcon trash(int s)  { return shape(s, UI.RED,   'X'); }
    public static ImageIcon refresh(int s){ return shape(s, UI.GOLD,  'R'); }
    public static ImageIcon money(int s)  { return shape(s, UI.GREEN, '$'); }
    public static ImageIcon person(int s) { return shape(s, UI.NAVY2, 'P'); }
    public static ImageIcon info(int s)   { return shape(s, UI.NAVY2, 'i'); }
    public static ImageIcon leaf(int s)   { return shape(s, UI.GREEN, 'L'); }

    private static ImageIcon shape(int s, Color bg, char ch) {
        BufferedImage img = new BufferedImage(s, s, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setColor(bg);
        g.fillRoundRect(0, 0, s-1, s-1, s/4, s/4);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, (int)(s * 0.7)));
        FontMetrics fm = g.getFontMetrics();
        String t = String.valueOf(ch);
        int tx = (s - fm.stringWidth(t)) / 2;
        int ty = (s - fm.getHeight()) / 2 + fm.getAscent();
        g.drawString(t, tx, ty);
        g.dispose();
        return new ImageIcon(img);
    }
}
