package Pertemuan14;
import java.util.Scanner;

public class KubusLimas22 {

    public static int LuasPersegi(int sisi){
        int luasPersegi = sisi * sisi;

        return luasPersegi;
    }

    public static int VolumeKubus(int sisi){
        int volumeKubus = sisi * sisi * sisi;

        return volumeKubus;
    }

    public static int LuasPermukaanKubus(int sisi){
        int luasPersegi = LuasPersegi(sisi);
        int luasPermukaanKubus = luasPersegi * 6;

        return luasPermukaanKubus;
    }

    public static double VolumeLimasPersegi(int sisi, int tinggi){
        int luasPersegi = LuasPersegi(sisi);
        double volumeLimas = (double) luasPersegi * tinggi / 3;

        return volumeLimas;
    }
    
    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);
        int pilihan, sisi, tinggi;

        System.out.println("===== MENU PILIHAN  =====");
        System.out.println("1. Program Luas Persegi");
        System.out.println("2. Program Volume Kubus");
        System.out.println("3. Program Luas Permukaan Kubus");
        System.out.println("4. Program Volume Limas Persegi");
        System.out.println("=========================");

        do {
            System.out.print("Masukkan pilihan anda: ");
            pilihan = ozo.nextInt();
            ozo.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nilai sisi: ");
                    sisi = ozo.nextInt();
                    int luasPersegi = LuasPersegi(sisi);
                    System.out.println("Luas persegi: " +  luasPersegi);
                    
                    break;
            
                case 2:
                    System.out.print("Masukkan nilai sisi: ");
                    sisi = ozo.nextInt();
                    int volumeKubus = VolumeKubus(sisi);
                    System.out.println("Volume kubus: " + volumeKubus);

                    break;

                case 3:
                    System.out.print("Masukkan nilai sisi: ");
                    sisi = ozo.nextInt();
                    System.out.print("Masukkan nilai tinggi: ");
                    tinggi = ozo.nextInt();
                    int luasPermukaanKubus = LuasPermukaanKubus(sisi);
                    System.out.println("Luas permukaan kubus: " + luasPermukaanKubus);

                    break;

                case 4:
                    System.out.print("Masukkan nilai sisi: ");
                    sisi = ozo.nextInt();
                    System.out.print("Masukkan nilai tinggi: ");
                    tinggi = ozo.nextInt();
                    double volumeLimas = VolumeLimasPersegi(sisi, tinggi);
                    System.out.println("Volume limas persegi: " + volumeLimas);

                    break;

                case 0:
                    System.out.println("===== PROGRAM SELESAI =====");
                    break;

                default:
                    System.out.println("Pilihan anda tidak valid, ulangi!");
                    break;
            }
        
            System.out.println();

        } while (pilihan != 0);

        ozo.close();
    } 
}