package Pertemuan15;
import java.util.Scanner;

public class Pegawai22 {

    public static int CariJamTerbanyak(int[] jamKerjaKaryawan){
        int max = jamKerjaKaryawan[0];

        for (int i = 1; i < jamKerjaKaryawan.length; i++) {
            if (jamKerjaKaryawan[i] > max) {
                max = jamKerjaKaryawan[i];
            }
        }
        return max;
    }

    public static String TentukanStatus(int totalJamKerja){
        String status;
        if (totalJamKerja > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);

        int jumlahkaryawan, totalJamKerja, jamTerbanyak, hariTertinggi;
        String status;

        System.out.print("Masukkan jumlah karyawan: ");
        jumlahkaryawan = ozo.nextInt();
        ozo.nextLine();

        String[] namaKaryawan = new String[jumlahkaryawan];
        int[][] jamKerja = new int[jumlahkaryawan][5];
        int[] totalJamHari = new int[5];

        for (int i = 0; i < jumlahkaryawan; i++) {
            System.out.print("Masukkan nama karyawan: ");
            namaKaryawan[i] = ozo.nextLine();
            totalJamKerja = 0;

            for (int j = 0; j < jamKerja[i].length; j++) {
                do {
                    System.out.print("  Masukkan jam kerja hari ke-" + (j+1) + ": ");
                    jamKerja[i][j] = ozo.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
                
                totalJamKerja += jamKerja[i][j];
                totalJamHari[j] += jamKerja[i][j];
            }
            ozo.nextLine();

            jamTerbanyak = CariJamTerbanyak(jamKerja[i]);
            status = TentukanStatus(totalJamKerja);

            System.out.println("Nama: " + namaKaryawan[i]);
            System.out.println("Total jam kerja: " + totalJamKerja);
            System.out.println("Jam terbanyak: " + jamTerbanyak);
            System.out.println("Status: " + status);
            System.out.println();
        }

        int max = totalJamHari[0];
        hariTertinggi = 0;

        for (int j = 1; j < totalJamHari.length; j++) {
            if (totalJamHari[j] > max) {
                max = totalJamHari[j];
                hariTertinggi = j;
            }
        }

        System.out.println("Hari tertinggi: " + (hariTertinggi+1));
        System.out.println("Jam kerja tertinggi: " + max);
        ozo.close();
    }
}
