package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmPeminjaman extends JFrame
{
    public FrmPeminjaman()
    {
        initComponents();
        tampilkanData();
        kosongkanForm();
    }

    public void kosongkanForm()
    {
        txtId.setText("0");
        txtIdAnggota.setText("");
        txtIdBuku.setText("");
        txtTanggalPinjam.setText("");
        txtTanggalKembali.setText("");
        lblNamaAnggota.setText("Nama Anggota");
        lblJudulBuku.setText("Judul Buku");
        Tema.terapkan(this, "FORM PEMINJAMAN");
    }

    public void tampilkanData()
    {
        String[] kolom = {"ID", "Nama Anggota", "Judul Buku", "Tgl Pinjam", "Tgl Kembali"};
        ArrayList<Peminjaman> list = new Peminjaman().getAll();
        Object rowData[] = new Object[5];

        tblPeminjaman.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for(Peminjaman pinjam : list)
        {
            rowData[0] = pinjam.getIdpeminjaman();
            rowData[1] = pinjam.getAnggota().getNama();
            rowData[2] = pinjam.getBuku().getJudul();
            rowData[3] = pinjam.getTanggalpinjam();
            rowData[4] = pinjam.getTanggalkembali();

            ((DefaultTableModel)tblPeminjaman.getModel()).addRow(rowData);
        }
    }

    private void btnCariAnggotaActionPerformed(java.awt.event.ActionEvent evt) {
        Anggota anggota = new Anggota().getById(Integer.parseInt(txtIdAnggota.getText()));
        lblNamaAnggota.setText(anggota.getIdanggota() == 0 ? "Tidak ditemukan" : anggota.getNama());
    }

    private void btnCariBukuActionPerformed(java.awt.event.ActionEvent evt) {
        Buku buku = new Buku().getById(Integer.parseInt(txtIdBuku.getText()));
        lblJudulBuku.setText(buku.getIdbuku() == 0 ? "Tidak ditemukan" : buku.getJudul());
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        Anggota anggota = new Anggota().getById(Integer.parseInt(txtIdAnggota.getText()));
        Buku buku = new Buku().getById(Integer.parseInt(txtIdBuku.getText()));

        if(anggota.getIdanggota() == 0 || buku.getIdbuku() == 0)
        {
            JOptionPane.showMessageDialog(this, "ID Anggota atau ID Buku tidak ditemukan");
            return;
        }

        Peminjaman pinjam = new Peminjaman();
        pinjam.setIdpeminjaman(Integer.parseInt(txtId.getText()));
        pinjam.setAnggota(anggota);
        pinjam.setBuku(buku);
        pinjam.setTanggalpinjam(txtTanggalPinjam.getText());
        pinjam.setTanggalkembali(txtTanggalKembali.getText());
        pinjam.save();

        txtId.setText(Integer.toString(pinjam.getIdpeminjaman()));
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        DefaultTableModel model = (DefaultTableModel)tblPeminjaman.getModel();
        int row = tblPeminjaman.getSelectedRow();

        Peminjaman pinjam = new Peminjaman().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        pinjam.delete();
        kosongkanForm();
        tampilkanData();
    }

    private void tblPeminjamanMouseClicked(java.awt.event.MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel)tblPeminjaman.getModel();
        int row = tblPeminjaman.getSelectedRow();
        Peminjaman pinjam = new Peminjaman().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

        txtId.setText(String.valueOf(pinjam.getIdpeminjaman()));
        txtIdAnggota.setText(String.valueOf(pinjam.getAnggota().getIdanggota()));
        txtIdBuku.setText(String.valueOf(pinjam.getBuku().getIdbuku()));
        txtTanggalPinjam.setText(pinjam.getTanggalpinjam());
        txtTanggalKembali.setText(pinjam.getTanggalkembali());
        lblNamaAnggota.setText(pinjam.getAnggota().getNama());
        lblJudulBuku.setText(pinjam.getBuku().getJudul());
    }

    private void initComponents()
    {
        setTitle("Peminjaman");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        pasang(new JLabel("ID"), 20, 20, 100, 25);
        pasang(txtId, 130, 20, 100, 25);
        txtId.setEnabled(false);

        pasang(new JLabel("ID Anggota"), 20, 55, 100, 25);
        pasang(txtIdAnggota, 130, 55, 100, 25);
        pasang(btnCariAnggota, 240, 55, 80, 25);
        pasang(lblNamaAnggota, 330, 55, 180, 25);

        pasang(new JLabel("ID Buku"), 20, 90, 100, 25);
        pasang(txtIdBuku, 130, 90, 100, 25);
        pasang(btnCariBuku, 240, 90, 80, 25);
        pasang(lblJudulBuku, 330, 90, 180, 25);

        pasang(new JLabel("Tanggal Pinjam"), 20, 125, 100, 25);
        pasang(txtTanggalPinjam, 130, 125, 190, 25);
        pasang(new JLabel("Format: YYYY/MM/DD"), 330, 125, 180, 25);

        pasang(new JLabel("Tanggal Kembali"), 20, 160, 100, 25);
        pasang(txtTanggalKembali, 130, 160, 190, 25);
        pasang(new JLabel("Format: YYYY/MM/DD"), 330, 160, 180, 25);

        pasang(btnSimpan, 20, 200, 90, 28);
        pasang(btnTambahBaru, 20, 240, 120, 28);
        pasang(btnHapus, 150, 240, 80, 28);
        pasang(new JScrollPane(tblPeminjaman), 20, 280, 500, 180);

        btnCariAnggota.addActionListener(this::btnCariAnggotaActionPerformed);
        btnCariBuku.addActionListener(this::btnCariBukuActionPerformed);
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        tblPeminjaman.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPeminjamanMouseClicked(evt);
            }
        });

        getContentPane().setPreferredSize(new java.awt.Dimension(540, 480));
        pack();
    }

    private void pasang(JComponent komponen, int x, int y, int lebar, int tinggi)
    {
        komponen.setBounds(x, y, lebar, tinggi);
        add(komponen);
    }

    public static void main(String[] args)
    {
        new FrmPeminjaman().setVisible(true);
    }

    private JTextField txtId = new JTextField();
    private JTextField txtIdAnggota = new JTextField();
    private JTextField txtIdBuku = new JTextField();
    private JTextField txtTanggalPinjam = new JTextField();
    private JTextField txtTanggalKembali = new JTextField();
    private JButton btnCariAnggota = new JButton("Cari");
    private JButton btnCariBuku = new JButton("Cari");
    private JLabel lblNamaAnggota = new JLabel();
    private JLabel lblJudulBuku = new JLabel();
    private JButton btnSimpan = new JButton("Simpan");
    private JButton btnTambahBaru = new JButton("Tambah Baru");
    private JButton btnHapus = new JButton("Hapus");
    private JTable tblPeminjaman = new JTable();
}