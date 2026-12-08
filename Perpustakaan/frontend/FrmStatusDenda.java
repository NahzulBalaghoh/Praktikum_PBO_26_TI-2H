package frontend;

import backend.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;

public class FrmStatusDenda extends JFrame
{
    private static final int BATAS_HARI = 7;
    private static final int DENDA_PER_HARI = 1000;

    private JTable tblStatus = new JTable();

    public FrmStatusDenda()
    {
        setTitle("Status dan Denda");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblJudul = new JLabel("STATUS & DENDA PEMINJAMAN", SwingConstants.CENTER);
        lblJudul.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 18));

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> tampilkanData());

        add(lblJudul, BorderLayout.NORTH);
        add(new JScrollPane(tblStatus), BorderLayout.CENTER);
        add(btnRefresh, BorderLayout.SOUTH);

        tampilkanData();
        setSize(850, 400);
        setLocationRelativeTo(null);
        Tema.terapkan(this, null);
    }

    private void tampilkanData()
    {
        String[] kolom = {"Nama Anggota", "Judul Buku", "Tgl Pinjam", "Jatuh Tempo",
                          "Tgl Kembali", "Status", "Denda"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0);

        for(Peminjaman pinjam : new Peminjaman().getAll())
        {
            LocalDate jatuhTempo = LocalDate.parse(pinjam.getTanggalpinjam()).plusDays(BATAS_HARI);
            boolean sudahKembali = pinjam.getTanggalkembali() != null;

            LocalDate akhir = sudahKembali
                    ? LocalDate.parse(pinjam.getTanggalkembali())
                    : LocalDate.now();
            long telat = Math.max(0, ChronoUnit.DAYS.between(jatuhTempo, akhir));

            String status;
            if(sudahKembali)
            {
                status = "Kembali";
            }
            else if(telat > 0)
            {
                status = "Terlambat";
            }
            else
            {
                status = "Dipinjam";
            }

            model.addRow(new Object[] {
                pinjam.getAnggota().getNama(),
                pinjam.getBuku().getJudul(),
                pinjam.getTanggalpinjam(),
                jatuhTempo,
                sudahKembali ? pinjam.getTanggalkembali() : "-",
                status,
                "Rp" + (telat * DENDA_PER_HARI)
            });
        }

        tblStatus.setModel(model);
    }

    public static void main(String[] args)
    {
        new FrmStatusDenda().setVisible(true);
    }
}