package backend;

import java.util.ArrayList;
import java.sql.*;

public class Peminjaman
{
    private int idpeminjaman;
    private Anggota anggota = new Anggota();
    private Buku buku = new Buku();
    private String tanggalpinjam;
    private String tanggalkembali;

    public int getIdpeminjaman() { return idpeminjaman; }
    public void setIdpeminjaman(int idpeminjaman) { this.idpeminjaman = idpeminjaman; }
    public Anggota getAnggota() { return anggota; }
    public void setAnggota(Anggota anggota) { this.anggota = anggota; }
    public Buku getBuku() { return buku; }
    public void setBuku(Buku buku) { this.buku = buku; }
    public String getTanggalpinjam() { return tanggalpinjam; }
    public void setTanggalpinjam(String tanggalpinjam) { this.tanggalpinjam = tanggalpinjam; }
    public String getTanggalkembali() { return tanggalkembali; }
    public void setTanggalkembali(String tanggalkembali) { this.tanggalkembali = tanggalkembali; }

    public Peminjaman()
    {

    }

    public Peminjaman(Anggota anggota, Buku buku, String tanggalpinjam, String tanggalkembali)
    {
        this.anggota = anggota;
        this.buku = buku;
        this.tanggalpinjam = tanggalpinjam;
        this.tanggalkembali = tanggalkembali;
    }

    private String sqlSelect()
    {
        return "SELECT p.*, a.nama AS nama, b.judul AS judul "
                + " FROM peminjaman p "
                + " LEFT JOIN anggota a ON p.idanggota = a.idanggota "
                + " LEFT JOIN buku b ON p.idbuku = b.idbuku ";
    }

    private ArrayList<Peminjaman> ambilData(String sql)
    {
        ArrayList<Peminjaman> ListPeminjaman = new ArrayList();
        ResultSet rs = DBHelper.selectQuery(sql);

        try
        {
            while(rs.next())
            {
                Peminjaman pinjam = new Peminjaman();
                pinjam.setIdpeminjaman(rs.getInt("idpeminjaman"));
                pinjam.getAnggota().setIdanggota(rs.getInt("idanggota"));
                pinjam.getAnggota().setNama(rs.getString("nama"));
                pinjam.getBuku().setIdbuku(rs.getInt("idbuku"));
                pinjam.getBuku().setJudul(rs.getString("judul"));
                pinjam.setTanggalpinjam(rs.getString("tanggalpinjam"));
                pinjam.setTanggalkembali(rs.getString("tanggalkembali"));

                ListPeminjaman.add(pinjam);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        return ListPeminjaman;
    }

    public Peminjaman getById(int id)
    {
        ArrayList<Peminjaman> list = ambilData(sqlSelect() + " WHERE p.idpeminjaman = '" + id + "'");
        return list.isEmpty() ? new Peminjaman() : list.get(0);
    }

    public ArrayList<Peminjaman> getAll()
    {
        return ambilData(sqlSelect());
    }

    public ArrayList<Peminjaman> search(String keyword)
    {
        return ambilData(sqlSelect() + " WHERE a.nama LIKE '%" + keyword + "%' "
                + " OR b.judul LIKE '%" + keyword + "%' ");
    }

    public void save()
    {
        
        String kembali = "NULL";
        if(tanggalkembali != null && !tanggalkembali.isEmpty())
        {
            kembali = "'" + tanggalkembali + "'";
        }

        if(getById(idpeminjaman).getIdpeminjaman() == 0)
        {
            String SQL = "INSERT INTO peminjaman (idanggota, idbuku, tanggalpinjam, tanggalkembali) VALUES("
                    + "     '" + anggota.getIdanggota() + "', "
                    + "     '" + buku.getIdbuku() + "', "
                    + "     '" + tanggalpinjam + "', "
                    + kembali + ")";
            this.idpeminjaman = DBHelper.insertQueryGetId(SQL);
        }
        else
        {
            String SQL = "UPDATE peminjaman SET "
                    + "     idanggota = '" + anggota.getIdanggota() + "', "
                    + "     idbuku = '" + buku.getIdbuku() + "', "
                    + "     tanggalpinjam = '" + tanggalpinjam + "', "
                    + "     tanggalkembali = " + kembali
                    + "     WHERE idpeminjaman = '" + idpeminjaman + "'";
            DBHelper.executeQuery(SQL);
        }
    }

    public void delete()
    {
        String SQL = "DELETE FROM peminjaman WHERE idpeminjaman = '" + idpeminjaman + "'";
        DBHelper.executeQuery(SQL);
    }
}