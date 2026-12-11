package frontend;

import backend.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;

public class FrmBukuTersedia extends JFrame
{
    private static final Color MARUN = new Color(110, 10, 40);
    private static final int PER_HALAMAN = 5;

    private ArrayList<Buku> semua = new ArrayList<>();
    private int halaman = 1;

    public FrmBukuTersedia()
    {
        initComponents();
        muat("");
        Tema.terapkan(this, "BUKU TERSEDIA");
        tblTersedia.setRowHeight(32);
    }

    private void muat(String keyword)
    {
        semua = new Buku().getTersedia(keyword);
        halaman = 1;
        tampilkanHalaman();
    }

    private void tampilkanHalaman()
    {
        int total = semua.size();
        int jumlahHalaman = Math.max(1, (total + PER_HALAMAN - 1) / PER_HALAMAN);
        if(halaman > jumlahHalaman)
        {
            halaman = jumlahHalaman;
        }
        if(halaman < 1)
        {
            halaman = 1;
        }
        int awal = (halaman - 1) * PER_HALAMAN;
        int akhir = Math.min(awal + PER_HALAMAN, total);

        String[] kolom = {"Judul", "Penulis", "Penerbit", "Kategori"};
        DefaultTableModel model = new DefaultTableModel(new Object[][] {}, kolom)
        {
            public boolean isCellEditable(int row, int column)
            {
                return false;
            }
        };

        for(int i = awal; i < akhir; i++)
        {
            Buku buku = semua.get(i);
            model.addRow(new Object[] {
                buku.getJudul(),
                buku.getPenulis(),
                buku.getPenerbit(),
                buku.getKategori().getNama()
            });
        }

        tblTersedia.setModel(model);
        int[] lebar = {220, 140, 130, 90};
        for(int i = 0; i < lebar.length; i++)
        {
            tblTersedia.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);
        }

        if(total == 0)
        {
            lblInfo.setText("Tidak ada buku yang tersedia.");
        }
        else
        {
            lblInfo.setText("Menampilkan " + (akhir - awal) + " dari " + total + " buku tersedia.");
        }

        bangunPaging(jumlahHalaman);
    }

    private void bangunPaging(int jumlahHalaman)
    {
        pnlPaging.removeAll();

        if(jumlahHalaman > 1)
        {
            if(halaman > 1)
            {
                pnlPaging.add(tombolHalaman("<", halaman - 1, false));
            }

            int selesai = Math.min(jumlahHalaman, Math.max(1, halaman - 2) + 4);
            int mulai = Math.max(1, selesai - 4);
            for(int i = mulai; i <= selesai; i++)
            {
                pnlPaging.add(tombolHalaman(String.valueOf(i), i, i == halaman));
            }

            if(halaman < jumlahHalaman)
            {
                pnlPaging.add(tombolHalaman(">", halaman + 1, false));
            }
        }

        pnlPaging.revalidate();
        pnlPaging.repaint();
    }

    private JButton tombolHalaman(String teks, int tujuan, boolean aktif)
    {
        JButton tombol = new JButton(teks);
        tombol.setUI(new BasicButtonUI());
        tombol.setBackground(aktif ? new Color(240, 200, 212) : Color.WHITE);
        tombol.setForeground(MARUN);
        tombol.setFont(Tema.font(12));
        tombol.setBorder(new EmptyBorder(4, 6, 4, 6));
        tombol.setFocusPainted(false);
        tombol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        tombol.setPreferredSize(new Dimension(36, 30));
        tombol.addActionListener(e -> {
            halaman = tujuan;
            tampilkanHalaman();
        });
        return tombol;
    }

    private void initComponents()
    {
        setTitle("Buku Tersedia");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        pasang(new JLabel("Cari Buku"), 20, 20, 100, 28);
        pasang(txtCari, 130, 20, 270, 28);
        pasang(btnCari, 410, 20, 80, 28);
        pasang(btnReset, 500, 20, 80, 28);

        pasang(lblInfo, 20, 58, 560, 25);

        tblTersedia.setFillsViewportHeight(true);
        tblTersedia.getTableHeader().setReorderingAllowed(false);
        tblTersedia.getTableHeader().setPreferredSize(new Dimension(560, 28));
        JScrollPane scroll = new JScrollPane(tblTersedia);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        pasang(scroll, 20, 92, 560, 190);

        pnlPaging.setOpaque(false);
        pasang(pnlPaging, 20, 292, 560, 32);

        btnCari.addActionListener(e -> muat(txtCari.getText().trim()));
        txtCari.addActionListener(e -> muat(txtCari.getText().trim()));
        btnReset.addActionListener(e -> {
            txtCari.setText("");
            muat("");
        });

        getContentPane().setPreferredSize(new Dimension(600, 345));
        pack();
    }

    private void pasang(JComponent komponen, int x, int y, int lebar, int tinggi)
    {
        komponen.setBounds(x, y, lebar, tinggi);
        add(komponen);
    }

    public static void main(String[] args)
    {
        new FrmBukuTersedia().setVisible(true);
    }

    private JTextField txtCari = new JTextField();
    private JButton btnCari = new JButton("Cari");
    private JButton btnReset = new JButton("Reset");
    private JLabel lblInfo = new JLabel();
    private JTable tblTersedia = new JTable();
    private JPanel pnlPaging = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
}