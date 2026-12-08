// Percobaan 8
package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.*; 

public class FrmBuku extends JFrame
{
    public FrmBuku()
    {
        initComponents();
        tampilkanData();
        tampilkanCmbKategori();
        kosongkanForm();
    }

    public void kosongkanForm()
    {
        txtIdBuku.setText("0");
        cmbKategori.setSelectedIndex(0);
        txtJudul.setText("");
        txtPenulis.setText("");
        txtPenerbit.setText("");
        Tema.terapkan(this, "FORM BUKU");
    }

    public void tampilkanData()
    {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        ArrayList<Buku> list = new Buku().getAll();
        Object rowData[] = new Object[5];

        tblBuku.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for(int i = 0; i < list.size(); i++)
        {
            rowData[0] = list.get(i).getIdbuku();
            rowData[1] = list.get(i).getKategori().getNama();
            rowData[2] = list.get(i).getJudul();
            rowData[3] = list.get(i).getPenulis();
            rowData[4] = list.get(i).getPenerbit();

            ((DefaultTableModel)tblBuku.getModel()).addRow(rowData);
        }
    }

    public void cari(String keyword)
    {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        ArrayList<Buku> list = new Buku().search(keyword);
        Object rowData[] = new Object[5];

        tblBuku.setModel(new DefaultTableModel(new Object[][] {}, kolom));

        for(Buku buku : list)
        {
            rowData[0] = buku.getIdbuku();
            rowData[1] = buku.getKategori().getNama();
            rowData[2] = buku.getJudul();
            rowData[3] = buku.getPenulis();
            rowData[4] = buku.getPenerbit();

            ((DefaultTableModel)tblBuku.getModel()).addRow(rowData);
        }
    }

    public void tampilkanCmbKategori()
    {
        cmbKategori.setModel(new DefaultComboBoxModel(new Kategori().getAll().toArray()));
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        Buku buku = new Buku();
        buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
        buku.setKategori((Kategori)cmbKategori.getSelectedItem());
        buku.setJudul(txtJudul.getText());
        buku.setPenulis(txtPenulis.getText());
        buku.setPenerbit(txtPenerbit.getText());
        buku.save();

        txtIdBuku.setText(Integer.toString(buku.getIdbuku()));

        tampilkanData();
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        DefaultTableModel model = (DefaultTableModel)tblBuku.getModel();
        int row = tblBuku.getSelectedRow();

        Buku buku = new Buku().getById(Integer.parseInt(model.getValueAt(row, 0).toString()));
        buku.delete();
        kosongkanForm();
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        cari(txtCari.getText());
    }

    private void tblBukuMouseClicked(java.awt.event.MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel)tblBuku.getModel();
        int row = tblBuku.getSelectedRow();
        Buku buku = new Buku();

        buku = buku.getById(Integer.parseInt(model.getValueAt(row, 0).toString()));

        txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
        cmbKategori.getModel().setSelectedItem(buku.getKategori());
        txtJudul.setText(buku.getJudul());
        txtPenerbit.setText(buku.getPenerbit());
        txtPenulis.setText(buku.getPenulis());
    }

    private void initComponents()
    {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        pasang(new JLabel("ID Buku"), 20, 20, 100, 25);
        pasang(txtIdBuku, 130, 20, 60, 25);
        txtIdBuku.setEnabled(false);
        pasang(new JLabel("Kategori"), 20, 52, 100, 25);
        pasang(cmbKategori, 130, 52, 200, 25);
        pasang(new JLabel("Judul"), 20, 84, 100, 25);
        pasang(txtJudul, 130, 84, 370, 25);
        pasang(new JLabel("Penerbit"), 20, 116, 100, 25);
        pasang(txtPenerbit, 130, 116, 200, 25);
        pasang(new JLabel("Penulis"), 20, 148, 100, 25);
        pasang(txtPenulis, 130, 148, 200, 25);
        pasang(btnSimpan, 20, 193, 90, 28);
        pasang(btnTambahBaru, 20, 231, 120, 28);
        pasang(btnHapus, 150, 231, 80, 28);
        pasang(txtCari, 245, 231, 170, 28);
        pasang(btnCari, 425, 231, 75, 28);
        pasang(new JScrollPane(tblBuku), 20, 269, 480, 180);

        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        btnTambahBaru.addActionListener(this::btnTambahBaruActionPerformed);
        btnCari.addActionListener(this::btnCariActionPerformed);
        tblBuku.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBukuMouseClicked(evt);
            }
        });

        getContentPane().setPreferredSize(new java.awt.Dimension(520, 469));
        pack();
    }

    private void pasang(JComponent komponen, int x, int y, int lebar, int tinggi)
    {
        komponen.setBounds(x, y, lebar, tinggi);
        add(komponen);
    }

    public static void main(String[] args)
    {
        new FrmBuku().setVisible(true);
    }

    private JTextField txtIdBuku = new JTextField();
    private JComboBox cmbKategori = new JComboBox();
    private JTextField txtJudul = new JTextField();
    private JTextField txtPenerbit = new JTextField();
    private JTextField txtPenulis = new JTextField();
    private JButton btnSimpan = new JButton("Simpan");
    private JButton btnHapus = new JButton("Hapus");
    private JButton btnTambahBaru = new JButton("Tambah Baru");
    private JTextField txtCari = new JTextField();
    private JButton btnCari = new JButton("Cari");
    private JTable tblBuku = new JTable();
}
