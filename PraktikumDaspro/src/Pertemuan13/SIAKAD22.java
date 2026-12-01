package Pertemuan13;
import java.util.Scanner;

public class SIAKAD22 {
    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMhs = ozo.nextInt();
        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlahMatkul = ozo.nextInt();
        int[][] nilai = new int[jumlahMhs][jumlahMatkul];
        
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i+1));
            double totalPerSiswa = 0;
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("   Nilai mata kuliah " + (j+1) + ": ");
                nilai[i][j] = ozo.nextInt();
                totalPerSiswa += nilai[i][j];
            }
            System.out.println("Nilai rata rata: " + totalPerSiswa/nilai[i].length);
        }
        System.out.println("\n======================");
        System.out.println("Rata-rata nilai setiap mata kuliah: ");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;
            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }
            System.out.println("Mata kuliah" + (j+1) + ": " +totalPerMatkul/nilai.length);
        }
        ozo.close();
    } 
}
