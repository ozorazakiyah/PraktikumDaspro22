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
    
    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.print("Masukkan panjang: ");
        p = ozo.nextInt();
        System.out.print("Masukkan lebar: ");
        l = ozo.nextInt();
        System.out.print("Masukkan tinggi: ");
        t = ozo.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah " + L);
        vol = hitungVolume(t, p, l);
        System.out.println("Volume balok adalah " + vol);

        ozo.close();
    }   
}
