package Pertemuan15;
import java.util.Scanner;

public class NilaiMhs22 {

    public static double HitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas){

        double nilaiAkhir = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);

        return nilaiAkhir;
    }

    public static String TentukanStatus(double na){
        String status = "";

        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);

        double kuis, uts, uas, totalTugas, rataTugas, na;
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        boolean tambahMhs;
        String namaMhs, status;
        double[] tugas = new double[5];

        do {
            System.out.print("Masukkan nama mahasiswa: ");
            namaMhs = ozo.nextLine();

            jumlahMhs++;

            do {
                System.out.print("Masukkan nilai kuis: ");
                kuis = ozo.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid. Ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Masukkan nilai uts: ");
                uts = ozo.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid. Ulangi!");
                }
            } while (uts < 0 || uts > 100);
            
            do {
                System.out.print("Masukkan nilai uas: ");
                uas = ozo.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid. Ulangi!");
                }
            } while (uas < 0 || uas > 100);

            totalTugas = 0;

            for (int i = 0; i < tugas.length; i++) {
                do {
                    System.out.print("Tugas ke-" + (i + 1) + ": ");
                    tugas[i]= ozo.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100) {
                         System.out.println("Nilai tidak valid. Ulangi!");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);
                totalTugas += tugas[i];
            }
            System.out.println("Nama mahasiwa: " + namaMhs);

            System.out.println("Total nilai tugas: " + totalTugas);

            rataTugas = totalTugas / tugas.length;
            System.out.println("Rata nilai tugas: " + rataTugas);

            totalTugas = 0;

            na = HitungNilaiAkhir(kuis, uts, uas, rataTugas);
            System.out.println("Nilai akhir mahasiswa: " + na);

            status = TentukanStatus(na);
            System.out.println("Status mahasiswa: " + status);

            if (status == "LULUS") {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Apakah ingin menambah mahasiswa (true/false): ");
            tambahMhs = ozo.nextBoolean();
            ozo.nextLine();

        } while (tambahMhs == true);

        System.out.println("Jumlah mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah mahasiswa lulus: " + jumlahLulus);
        System.out.println("Jumlah mahasiswa tidak lulus: " + jumlahTidakLulus);
        ozo.close();
    }
}
