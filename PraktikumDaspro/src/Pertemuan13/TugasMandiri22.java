package Pertemuan13;
import java.util.Scanner;

public class TugasMandiri22 {
    public static void main(String[] args) {
         Scanner ozo = new Scanner(System.in);

        int[][] hasil = new int[10][6];
        double totalSeluruh = 0;

        System.out.println("=== INPUT DATA SURVEI KEPUASAN PELANGGAN (NILAI 1-5) ===");
        for (int i = 0; i < hasil.length; i++) {
            int totalResponden = 0;
            System.out.println("\nResponden ke-" + (i + 1) + ":");

            for (int j = 0; j < hasil[i].length; j++) {
                int nilai;
                do {
                    System.out.print("  Masukkan nilai Pertanyaan ke-" + (j + 1) + " (1-5): ");
                    nilai = ozo.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("  Nilai harus antara 1 sampai 5. Silakan ulangi.");
                    }
                } while (nilai < 1 || nilai > 5);

                hasil[i][j] = nilai;
                totalResponden += nilai;
                totalSeluruh += nilai;
            }

            double rataResponden = (double) totalResponden / hasil[i].length;
            System.out.printf("-> Rata-rata Responden ke-%d: %.2f\n", (i + 1), rataResponden);
        }

        System.out.println("\n=== RATA-RATA PER PERTANYAAN ===");
        for (int j = 0; j < hasil[0].length; j++) {
            double totalPertanyaan = 0;

            for (int i = 0; i < hasil.length; i++) {
                totalPertanyaan += hasil[i][j];
            }

            double rataPertanyaan = totalPertanyaan / hasil.length;
            System.out.printf("Pertanyaan ke-%d: %.2f\n", (j + 1), rataPertanyaan);
        }

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        double rataKeseluruhan = totalSeluruh / (hasil.length * hasil[0].length);
        System.out.printf("Rata-rata keseluruhan survei: %.2f\n", rataKeseluruhan);

        System.out.println("\nProgram selesai.");

        ozo.close();
    }
}