package frontend;

import java.awt.*;
import java.util.function.Supplier;
import javax.swing.*;

public class Dashboard extends JFrame
{
    public Dashboard()
    {
        setTitle("Perpustakaan Digital");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        Tema.Latar latar = new Tema.Latar();
        setContentPane(latar);

        JLabel lblSelamat = new JLabel("SELAMAT DATANG DI PERPUSTAKAAN", SwingConstants.CENTER);
        lblSelamat.setForeground(Color.WHITE);
        lblSelamat.setFont(Tema.font(28));
        lblSelamat.setBounds(0, 220, Tema.LEBAR, 40);
        latar.add(lblSelamat);

        menu(latar, 0, "ANGGOTA", () -> new FrmAnggota());
        menu(latar, 1, "BUKU", () -> new FrmBuku());
        menu(latar, 2, "KATEGORI", () -> new FrmKategori());
        menu(latar, 3, "PEMINJAMAN", () -> new FrmPeminjaman());
        menu(latar, 4, "STATUS DENDA", () -> new FrmStatusDenda());
        menu(latar, 5, "BUKU TERSEDIA", () -> new FrmBukuTersedia());

        pack();
        setLocationRelativeTo(null);
    }

    private void menu(JPanel latar, int urutan, String teks, Supplier<JFrame> form)
    {
        Menu tombol = new Menu(urutan, teks);
        tombol.setBounds(55 + urutan * 170, 330, 140, 116);
            tombol.addActionListener(e -> {
                JPanel halaman = (JPanel) form.get().getContentPane();

                    JButton btnKembali = new JButton() {
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(Color.WHITE);
                        g2.fillOval(0, 0, 40, 40);
                        g2.setColor(new Color(110, 10, 40));
                        g2.setStroke(new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                        g2.drawLine(23, 12, 15, 20);
                        g2.drawLine(15, 20, 23, 28);
                        g2.dispose();
                    }
                };
                btnKembali.setBounds(Tema.LEBAR - 70, 12, 40, 40);
                btnKembali.setContentAreaFilled(false);
                btnKembali.setBorderPainted(false);
                btnKembali.setFocusPainted(false);
                btnKembali.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                btnKembali.addActionListener(ev -> {
                    setContentPane(latar);
                    revalidate();
                    repaint();
                });
                halaman.add(btnKembali);

                setContentPane(halaman);
                revalidate();
                repaint();
        });
        latar.add(tombol);
    }

    
    private static class Menu extends JButton
    {
        private final int ikon;
        private final String teks;

        Menu(int ikon, String teks)
        {
            this.ikon = ikon;
            this.teks = teks;
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setRolloverEnabled(true);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(new Color(255, 255, 255, getModel().isRollover() ? 100 : 55));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 22, 22);

            g2.setFont(Tema.font(12));
            g2.setColor(Color.WHITE);
            int x = (getWidth() - g2.getFontMetrics().stringWidth(teks)) / 2;
            g2.drawString(teks, x, 92);

            g2.translate(getWidth() / 2 - 25, 18);
            gambarIkon(g2);
            g2.dispose();
        }

        private void gambarIkon(Graphics2D g)
        {
            Color gelap = new Color(120, 50, 70);
            g.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            if(ikon == 0)         
            {
                g.fillRoundRect(0, 3, 50, 38, 8, 8);
                g.setColor(gelap);
                g.drawLine(2, 12, 48, 12);
                g.fillOval(10, 18, 9, 9);
                g.fillRoundRect(7, 28, 15, 8, 6, 6);
                g.drawLine(29, 22, 42, 22);
                g.drawLine(29, 31, 42, 31);
            }
            else if(ikon == 1)    
            {
                for(int i = 0; i < 3; i++)
                {
                    g.setColor(Color.WHITE);
                    g.fillRoundRect(5 + i * 10, i * 4, 20, 36, 5, 5);
                    g.setColor(gelap);
                    g.drawRoundRect(5 + i * 10, i * 4, 20, 36, 5, 5);
                }
            }
            else if(ikon == 2)     
            {
                g.fillRoundRect(7, 3, 16, 16, 4, 4);
                g.fillRoundRect(28, 3, 16, 16, 4, 4);
                g.fillRoundRect(7, 24, 16, 16, 4, 4);
                g.fillOval(28, 24, 16, 16);
            }
            else if(ikon == 3)     
            {
                g.drawLine(9, 10, 9, 40);
                g.drawLine(9, 40, 36, 40);
                g.fillRoundRect(15, 2, 29, 33, 6, 6);
                g.setColor(gelap);
                g.fillPolygon(new int[] {23, 33, 33, 28, 23}, new int[] {2, 2, 16, 12, 16}, 5);
            }
            else if(ikon == 4)
            {
                g.fillRoundRect(5, 6, 40, 36, 8, 8);
                g.drawLine(15, 2, 15, 9);
                g.drawLine(35, 2, 35, 9);
                g.setColor(gelap);
                g.drawLine(7, 17, 43, 17);
                g.fillRoundRect(33, 25, 6, 12, 4, 4);
                g.fillOval(33, 39, 6, 6);
            }
            else
            {
                g.setColor(Color.WHITE);
                g.fillRoundRect(3, 2, 32, 40, 6, 6);
                g.setColor(gelap);
                g.drawLine(9, 12, 28, 12);
                g.drawLine(9, 20, 22, 20);
                g.fillOval(28, 26, 20, 20);
                g.setColor(Color.WHITE);
                g.drawLine(33, 36, 37, 40);
                g.drawLine(37, 40, 44, 31);
            }
        }
    }

    public static void main(String[] args)
    {
        new Dashboard().setVisible(true);
    }
}