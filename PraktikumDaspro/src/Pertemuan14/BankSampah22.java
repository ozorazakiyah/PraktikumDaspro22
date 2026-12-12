package Pertemuan14;
import java.util.Scanner;

public class BankSampah22 {
    public static double[] InputSetoran(int jumlahNasabah){
        Scanner ozo = new Scanner(System.in);
        double[] jumlahSetoran = new double[jumlahNasabah];

        for (int i = 0; i < jumlahSetoran.length; i++) {
            System.out.print("Masukkan jumlah setoran ke-" + (i + 1) + ": ");
            jumlahSetoran[i] = ozo.nextDouble();
        }

        ozo.close();
        return jumlahSetoran;
    }

    public static void TampilSetoran(double[] InputSetoran){
        for (int i = 0; i < InputSetoran.length; i++) {
            System.out.println("Nasabah ke-" + (i+1) + ": " + InputSetoran[i] + " kg");
        }
    }

    public static double TotalSetoran(double[] InputSetoran){
        double beratTotal = 0;
        for (int i = 0; i < InputSetoran.length; i++) {
            beratTotal += InputSetoran[i];
        }

        return beratTotal;
    }

    public static double[] HitungSaldo(double[] InputSetoran, int hargaPerKG){
        double[] saldo = new double[InputSetoran.length];
        
        for (int i = 0; i < InputSetoran.length; i++) {
            saldo[i] = InputSetoran[i] * hargaPerKG;
        }

        return saldo;
    }

    public static int NasabahTerbanyak(double[] InputSetoran){
        int indeksMax = 0;

        for (int i = 1; i < InputSetoran.length; i++) {
            if (InputSetoran[i] > InputSetoran[indeksMax]) {
                indeksMax = i;
            }
        }

        return indeksMax;
    }

    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);

        System.out.print("Masukkan jumlah nasabah: ");
        int jumlahNasabah = ozo.nextInt();
        int hargaPerKG = 3000;

        double[] hasilSetoran = InputSetoran(jumlahNasabah);
        System.out.println();
        System.out.println("===== REKAP BANK SAMPAH =====");

        TampilSetoran(hasilSetoran);

        double beratTotal = TotalSetoran(hasilSetoran);
        System.out.println("  Berat setoran seluruh nasabah: " + beratTotal + " kg");

        double[] saldoNaasabah = HitungSaldo(hasilSetoran, hargaPerKG);
        for (int i = 0; i < saldoNaasabah.length; i++) {
            System.out.println("Saldo nasabah ke-" + (i+1) + ": Rp." + saldoNaasabah[i]);
        }

        int nasabahMax = NasabahTerbanyak(saldoNaasabah);
        System.out.println("  Nasabah dengan setoran terbanyak adalah nasabah ke-" + (nasabahMax+1));

        ozo.close();
    }
}
