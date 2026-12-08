package frontend;

import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.JTableHeader;

public class Tema
{
    public static final int LEBAR = 1100;
    public static final int TINGGI = 630;
    private static final Color MARUN = new Color(110, 10, 40);

    public static Font font(int ukuran)
    {
        Font f = new Font("Montserrat", Font.BOLD, ukuran);
            return f.getFamily().equals("Montserrat") ? f : new Font("Segoe UI", Font.BOLD, ukuran);
    }

    public static class Latar extends JPanel
    {
        private Image gambar;

        public Latar()
        {
            setLayout(null);
            setPreferredSize(new Dimension(LEBAR, TINGGI));
            try
            {
                File file = new File("assets/background.png");
                if(file.exists())
                {
                    gambar = ImageIO.read(file);
                }
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        }

        protected void paintComponent(Graphics g)
        {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();

            if(gambar != null)
            {
                g2.drawImage(gambar, 0, 0, w, h, null);
            }
            else
            {
                
                g2.setPaint(new LinearGradientPaint(0, 0, 260, 180,
                        new float[] {0f, 0.5f, 1f},
                        new Color[] {new Color(45, 0, 14), new Color(128, 12, 50), new Color(45, 0, 14)},
                        MultipleGradientPaint.CycleMethod.REFLECT));
                g2.fillRect(0, 0, w, h);
               
                g2.setPaint(new GradientPaint(0, h, new Color(0, 0, 0, 235), w / 2f, h / 3f, new Color(0, 0, 0, 0)));
                g2.fillRect(0, 0, w, h);
               
                g2.setColor(new Color(255, 190, 205, 45));
                for(int y = 3; y < h; y += 9)
                {
                    for(int x = 3; x < w; x += 9)
                    {
                        g2.fillOval(x, y, 4, 4);
                    }
                }
            }

            g2.setColor(new Color(255, 255, 255, 50));
            g2.fillRect(0, 0, w, 64);
            g2.setColor(Color.WHITE);
            g2.setFont(font(17));
            g2.drawString("PERPUSTAKAAN DIGITAL", 32, 39);
            g2.dispose();
        }
    }

    
    private static class Kartu extends JPanel
    {
        Kartu()
        {
            super(new BorderLayout());
            setOpaque(false);
            setBorder(new EmptyBorder(8, 20, 8, 20));
        }

        protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(20, 0, 8, 150));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
            g2.dispose();
        }
    }

    
    public static void terapkan(JFrame form, String judul)
    {
        JPanel isi = (JPanel) form.getContentPane();
        if(!isi.isPreferredSizeSet())
        {
            isi.setPreferredSize(new Dimension(880, 440));
        }
        isi.setOpaque(false);
        gaya(isi);

        Kartu kartu = new Kartu();
        kartu.add(isi);
        Latar latar = new Latar();
        Dimension d = kartu.getPreferredSize();
        int atas = 72;

        if(judul != null)
        {
            JLabel lbl = new JLabel(judul, SwingConstants.CENTER);
            lbl.setForeground(Color.WHITE);
            lbl.setFont(font(22));
            lbl.setBounds(0, 70, LEBAR, 32);
            latar.add(lbl);
            atas = 108;
        }

        kartu.setBounds((LEBAR - d.width) / 2, atas, d.width, d.height);
        latar.add(kartu);

        form.setContentPane(latar);
        form.setTitle("Perpustakaan Digital");
        form.pack();
        form.setLocationRelativeTo(null);
    }

   
    private static void gaya(Container wadah)
    {
        for(Component c : wadah.getComponents())
        {
            if(c instanceof JLabel)
            {
                c.setForeground(Color.WHITE);
                if(c.getFont().getSize() < 16)
                {
                    c.setFont(font(12));
                }
            }
            else if(c instanceof JTextField)
            {
                JTextField txt = (JTextField) c;
                txt.setBorder(new EmptyBorder(2, 8, 2, 8));
                txt.setDisabledTextColor(Color.GRAY);
            }
            else if(c instanceof JButton)
            {
                JButton btn = (JButton) c;
                btn.setUI(new BasicButtonUI());
                btn.setBackground(Color.WHITE);
                btn.setForeground(MARUN);
                btn.setFont(font(12));
                btn.setBorder(new EmptyBorder(4, 6, 4, 6));
                btn.setFocusPainted(false);
                btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }
            else if(c instanceof JComboBox)
            {
                c.setBackground(Color.WHITE);
            }
            else if(c instanceof JScrollPane)
            {
                JScrollPane scroll = (JScrollPane) c;
                scroll.getViewport().setBackground(Color.WHITE);
                scroll.setBorder(null);
                if(scroll.getViewport().getView() instanceof JTable)
                {
                    gayaTabel((JTable) scroll.getViewport().getView());
                }
            }
        }
    }

    private static void gayaTabel(JTable tabel)
    {
        tabel.setRowHeight(24);
        tabel.setSelectionBackground(new Color(240, 200, 212));
        tabel.setSelectionForeground(Color.BLACK);
        tabel.setGridColor(new Color(225, 215, 218));
        JTableHeader header = tabel.getTableHeader();
        header.setBackground(MARUN);
        header.setForeground(Color.WHITE);
        header.setFont(font(12));
    }
}