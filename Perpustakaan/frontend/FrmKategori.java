// Percobaan 6 
package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.*; 

public class FrmKategori extends JFrame
{
    public FrmKategori()
    {
        initComponents();
        tampilkanData();
        kosongkanForm();
    }

    public void kosongkanForm()
    {
        txtIdKategori.setText("0");
        txtNama.setText("");
        txtKeterangan.setText("");
        Tema.terapkan(this, "FORM KATEGORI");
    }

    public void tampilkanData()
    {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        ArrayList<Kategori> list = new Kategori().getAll();
        Object rowData[] = new Object[3];

        tblKategori.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for(Kategori kat : list)
        {
            rowData[0] = kat.getIdkategori();
            rowData[1] = kat.getNama();
            rowData[2] = kat.getKeterangan();

            ((DefaultTableModel)tblKategori.getModel()).addRow(rowData);
        }
    }

    public void cari(String keyword)
    {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        ArrayList<Kategori> list = new Kategori().search(keyword);
        Object rowData[] = new Object[3];

        tblKategori.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for(Kategori kat : list)
        {
            rowData[0] = kat.getIdkategori();
            rowData[1] = kat.getNama();
            rowData[2] = kat.getKeterangan();

            ((DefaultTableModel)tblKategori.getModel()).addRow(rowData);
        }
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        Kategori kat = new Kategori();
        kat.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
        kat.setNama(txtNama.getText());
        kat.setKeterangan(txtKeterangan.getText());
        kat.save();
        txtIdKategori.setText(Integer.toString(kat.getIdkategori()));
        tampilkanData();
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        DefaultTableModel model = (DefaultTableModel)tblKategori.getModel();
        int row = tblKategori.getSelectedRow();

        Kategori kat = new Kategori().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        kat.delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        cari(txtCari.getText());
    }

    private void tblKategoriMouseClicked(java.awt.event.MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel)tblKategori.getModel();
        int row = tblKategori.getSelectedRow();

        txtIdKategori.setText(model.getValueAt(row, 0).toString());
        txtNama.setText(model.getValueAt(row, 1).toString());
        txtKeterangan.setText(model.getValueAt(row, 2).toString());
    }

    
    private void initComponents()
    {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        pasang(new JLabel("ID Kategori"), 20, 20, 100, 25);
        pasang(txtIdKategori, 130, 20, 60, 25);
        txtIdKategori.setEnabled(false);
        pasang(new JLabel("Nama Kategori"), 20, 52, 100, 25);
        pasang(txtNama, 130, 52, 200, 25);
        pasang(new JLabel("Keterangan"), 20, 84, 100, 25);
        pasang(txtKeterangan, 130, 84, 200, 25);
        pasang(btnSimpan, 20, 129, 90, 28);
        pasang(btnTambahBaru, 20, 167, 120, 28);
        pasang(btnHapus, 150, 167, 80, 28);
        pasang(txtCari, 245, 167, 170, 28);
        pasang(btnCari, 425, 167, 75, 28);
        pasang(new JScrollPane(tblKategori), 20, 205, 480, 180);

        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnCari.addActionListener(this::btnCariActionPerformed);
        tblKategori.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKategoriMouseClicked(evt);
            }
        });

        getContentPane().setPreferredSize(new java.awt.Dimension(520, 405));
        pack();
    }

    private void pasang(JComponent komponen, int x, int y, int lebar, int tinggi)
    {
        komponen.setBounds(x, y, lebar, tinggi);
        add(komponen);
    }

    public static void main(String[] args)
    {
        new FrmKategori().setVisible(true);
    }

    private JTextField txtIdKategori = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextField txtKeterangan = new JTextField();
    private JButton btnSimpan = new JButton("Simpan");
    private JButton btnHapus = new JButton("Hapus");
    private JButton btnTambahBaru = new JButton("Tambah Baru");
    private JTextField txtCari = new JTextField();
    private JButton btnCari = new JButton("Cari");
    private JTable tblKategori = new JTable();
}
