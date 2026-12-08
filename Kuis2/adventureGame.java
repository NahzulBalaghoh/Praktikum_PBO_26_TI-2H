package Kuis2;

public class adventureGame {
    public static void main(String[] args) {
        monster mon = new monster("T-Rex", 100);
        robot rbt = new robot("Macross", 90);
        
        mon.hancurkan(new gedung());
        rbt.hancurkan(new tiang());
    }
}
