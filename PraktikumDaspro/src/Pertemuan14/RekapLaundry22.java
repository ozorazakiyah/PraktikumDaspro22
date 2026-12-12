package Pertemuan14;
import java.util.Scanner;

public class RekapLaundry22 {

    public static int[][] InputDataCucian(String[] Layanan, String[] Hari){
        Scanner ozo = new Scanner(System.in);
        int beratCucian[][] = new int[Layanan.length][Hari.length];

        for (int i = 0; i < Layanan.length; i++) {
            System.out.println("Masukkan data cucian untuk layanan " + Layanan[i]);
            for (int j = 0; j < Hari.length; j++) {
                System.out.print("  Masukkan data hari " + Hari[j] + ": ");
                beratCucian[i][j] = ozo.nextInt();
            }
        }
        ozo.close();
        return beratCucian;
    }

    public static void TampilDataCucian(int[][] beratCucian, String[] Layanan, int[] harga, String[] Hari){
        System.out.println();
        System.out.printf("| %-14s | %-11s |" , "Layanan" , "Harga/kg" );
        for (int i = 0; i < Hari.length; i++) {
            System.out.printf(" %-10s |" , Hari[i]);
        }
        System.out.println();
        System.out.println("-".repeat(32 + Hari.length * 13));

        for (int i = 0; i < Layanan.length; i++) {
            System.out.printf("| %-14s | Rp %-8s |" , Layanan[i], harga[i]);
            for (int j = 0; j < Hari.length; j++) {
                System.out.printf(" %-10d |" , beratCucian[i][j]);
            }
            System.out.println();
            System.out.println("-".repeat(32 + Hari.length * 13));
        }
    }

    public static int totalPerLayanan(int[][] beratCucian, int idxLayanan){
        int total = 0;
        for (int i = 0; i < beratCucian[idxLayanan].length; i++) {
            total += beratCucian[idxLayanan][i];
        }
        return total;
    }

    public static void LayananTertinggi(int[][] beratCucian, String[] Layanan){
        int max = -1;
        int idxMax = 0;

        for (int i = 0; i < Layanan.length; i++) {
            int total = totalPerLayanan(beratCucian, i);
            if (total > max) {
                max = total;
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan berat cucian tertinggi adalah ^" + Layanan[idxMax] + "^ dengan total: " + max + " kg");
    }

    public static int hariTersibuk(int[][] beratCucian){
        int maxTotalHari = -1;
        int idxMaxHari = 0;

        for (int j = 0; j < beratCucian[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < beratCucian.length; i++) {
                totalHari += beratCucian[i][j];
            }
            if (totalHari > maxTotalHari) {
                maxTotalHari = totalHari;
                idxMaxHari = j;
            }
        }
        return idxMaxHari;
    }

    public static void hitungPendapatan(int[][] beratCucian, String[] Layanan, int[] harga){
        System.out.println("=== PENDAPATAN ===");
        int totalSeluruh = 0;
        for (int i = 0; i < Layanan.length; i++) {
            int beratLayanan = totalPerLayanan(beratCucian, i);
            int pendapatanLayanan = beratLayanan * harga[i];
            totalSeluruh += pendapatanLayanan;

            System.out.println(Layanan[i] + ": Rp." + pendapatanLayanan);
        }
        System.out.println("Total pendapatan keseluruhan: Rp." + totalSeluruh);
    }

    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = ozo.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = ozo.nextInt();
        ozo.nextLine();
        
        String Layanan[] = new String[jumlahLayanan];
        String Hari[] = new String[jumlahHari];
        int harga[] = new int[jumlahLayanan];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Masukkan nama layanan ke-" + (i+1) + ": ");
            Layanan[i] = ozo.nextLine();

            System.out.print("Masukkan harga per kg: Rp.");
            harga[i] = ozo.nextInt();
            ozo.nextLine();
        }

        System.out.println();
        System.out.println("===== INPUT DATA =====");

        for (int i = 0; i < jumlahHari; i++) {
            Hari[i] = "Hari ke-" + (i+1);
        }
        
        int[][] dataBeratCucian = InputDataCucian(Layanan, Hari);

        TampilDataCucian(dataBeratCucian, Layanan, harga, Hari);

        System.out.println();
        System.out.println("=== TOTAL BERAT CUCIAN SELAMA " + jumlahHari + " HARI ===");
        for (int i = 0; i < Layanan.length; i++) {
            System.out.println(Layanan[i] + ": " + totalPerLayanan(dataBeratCucian, i) + " kg");
        }

        LayananTertinggi(dataBeratCucian, Layanan);

        int indeksTersibuk = hariTersibuk(dataBeratCucian);
        int totalTersibuk = 0;
        for (int i = 0; i < Layanan.length; i++) {
            totalTersibuk += dataBeratCucian[i][indeksTersibuk];
        }
        System.out.println("Hari tersibuk adalah ^" + Hari[indeksTersibuk] + "^ dengan total: " + totalTersibuk + " kg");

        System.out.println();

        hitungPendapatan(dataBeratCucian, Layanan, harga);

        ozo.close();
    }
}
