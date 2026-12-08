// Percobaan 7 
package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;

public class FrmAnggota extends JFrame
{
    public FrmAnggota()
    {
        initComponents();
        tampilkanData();
        kosongkanForm();
    }

    public void kosongkanForm()
    {
        txtIdAnggota.setText("0");
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");
        Tema.terapkan(this, "FORM ANGGOTA");
    }

    public void tampilkanData()
    {
        String[] kolom = {"ID", "Nama", "Alamat", "Telepon"};
        ArrayList<Anggota> list = new Anggota().getAll();
        Object rowData[] = new Object[4];

        tblAnggota.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for(Anggota anggota : list)
        {
            rowData[0] = anggota.getIdanggota();
            rowData[1] = anggota.getNama();
            rowData[2] = anggota.getAlamat();
            rowData[3] = anggota.getTelepon();

            ((DefaultTableModel)tblAnggota.getModel()).addRow(rowData);
        }
    }

    public void cari(String keyword)
    {
        String[] kolom = {"ID", "Nama", "Alamat", "Telepon"};
        ArrayList<Anggota> list = new Anggota().search(keyword);
        Object rowData[] = new Object[4];

        tblAnggota.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for(Anggota anggota : list)
        {
            rowData[0] = anggota.getIdanggota();
            rowData[1] = anggota.getNama();
            rowData[2] = anggota.getAlamat();
            rowData[3] = anggota.getTelepon();

            ((DefaultTableModel)tblAnggota.getModel()).addRow(rowData);
        }
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        Anggota anggota = new Anggota();
        anggota.setIdanggota(Integer.parseInt(txtIdAnggota.getText()));
        anggota.setNama(txtNama.getText());
        anggota.setAlamat(txtAlamat.getText());
        anggota.setTelepon(txtTelepon.getText());
        anggota.save();
        txtIdAnggota.setText(Integer.toString(anggota.getIdanggota()));
        tampilkanData();
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        DefaultTableModel model = (DefaultTableModel)tblAnggota.getModel();
        int row = tblAnggota.getSelectedRow();

        Anggota anggota = new Anggota().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        anggota.delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        cari(txtCari.getText());
    }

    private void tblAnggotaMouseClicked(java.awt.event.MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel)tblAnggota.getModel();
        int row = tblAnggota.getSelectedRow();

        txtIdAnggota.setText(model.getValueAt(row, 0).toString());
        txtNama.setText(model.getValueAt(row, 1).toString());
        txtAlamat.setText(model.getValueAt(row, 2).toString());
        txtTelepon.setText(model.getValueAt(row, 3).toString());
    }

   
    private void initComponents()
    {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        pasang(new JLabel("ID Anggota"), 20, 20, 100, 25);
        pasang(txtIdAnggota, 130, 20, 60, 25);
        txtIdAnggota.setEnabled(false);
        pasang(new JLabel("Nama"), 20, 52, 100, 25);
        pasang(txtNama, 130, 52, 200, 25);
        pasang(new JLabel("Alamat"), 20, 84, 100, 25);
        pasang(txtAlamat, 130, 84, 300, 25);
        pasang(new JLabel("Telepon"), 20, 116, 100, 25);
        pasang(txtTelepon, 130, 116, 200, 25);
        pasang(btnSimpan, 20, 161, 90, 28);
        pasang(btnTambahBaru, 20, 199, 120, 28);
        pasang(btnHapus, 150, 199, 80, 28);
        pasang(txtCari, 245, 199, 170, 28);
        pasang(btnCari, 425, 199, 75, 28);
        pasang(new JScrollPane(tblAnggota), 20, 237, 480, 180);

        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnCari.addActionListener(this::btnCariActionPerformed);
        tblAnggota.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAnggotaMouseClicked(evt);
            }
        });

        getContentPane().setPreferredSize(new java.awt.Dimension(520, 437));
        pack();
    }

    private void pasang(JComponent komponen, int x, int y, int lebar, int tinggi)
    {
        komponen.setBounds(x, y, lebar, tinggi);
        add(komponen);
    }

    public static void main(String[] args)
    {
        new FrmAnggota().setVisible(true);
    }

    private JTextField txtIdAnggota = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextField txtAlamat = new JTextField();
    private JTextField txtTelepon = new JTextField();
    private JButton btnSimpan = new JButton("Simpan");
    private JButton btnHapus = new JButton("Hapus");
    private JButton btnTambahBaru = new JButton("Tambah Baru");
    private JTextField txtCari = new JTextField();
    private JButton btnCari = new JButton("Cari");
    private JTable tblAnggota = new JTable();
}
