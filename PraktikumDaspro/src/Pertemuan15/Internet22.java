package Pertemuan15;
import java.util.Scanner;

public class Internet22 {
    public static double HitungRata(double[] hasilUji, int jumlahGagal){
        double total = 0;
        double rata;
        int jumlalahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlalahBerhasil == 0) {
            return 0;
        }
        rata = total / jumlalahBerhasil;

        return rata;
    }

    public static String TentukanStatus(double rataRata){
        String status;

        if (rataRata >= 20) {
           status = "LAYAK";
        } else {
           status = "TIDAK LAYAK";
        }

        return status;
    }

    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji ke=" + (i+1) + " (Mbps): ");
            hasilUji[i] = ozo.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = HitungRata(hasilUji, jumlahGagal);
        System.out.println("Rata rata uji berhasil: " + rataRata);
        String status = TentukanStatus(rataRata);
        System.out.println("Status: " + status);

        ozo.close();
    }   
}
