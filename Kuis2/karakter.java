package Kuis2;

public class karakter {
    public String nama;

    public void hancurkan(destroyAble da) {
        da.hancur();
        System.out.println(" oleh " + this.nama);
    }
}
