package Pertemuan14;
import java.util.Scanner;

public class HitungBalok22 {

    static int hitungLuas(int pjg, int lbr){
        int Luas = pjg * lbr;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b){
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t){
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPermukaan;
    }

    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);

        int[][] balok = {{2,3,4}, {5,6,7}, {8,9,10}};

        for (int i = 0; i < balok.length; i++) {
            int p = balok[i][0];
            int l = balok[i][1];
            int t = balok[i][2];

            System.out.println("Balok ke-" + (i+1) + ": ");
            System.out.println("Luas Permukaan: " + hitungLuasPermukaanBalok(p, l, t));
            System.out.println("Volume Balok: " + hitungVolume(t, p, l));
       }
        ozo.close();
    }   
}
