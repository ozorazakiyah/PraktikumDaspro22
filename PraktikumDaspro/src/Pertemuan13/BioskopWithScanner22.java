package Pertemuan13;
import java.util.Scanner;

public class BioskopWithScanner22 {
    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);

        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];
        boolean kondisi = false;

        while (!kondisi) {
            System.out.println("==================== MENU ====================");
            System.out.println("1. Menginput data penonton");
            System.out.println("2. Tampilkan data penonton");
            System.out.println("3. Keluar dari program");
            System.out.print("Masukkan menu yang ingin dipilih (1,2,3): ");
            menu = ozo.nextInt();
            ozo.nextLine();
            System.out.println("==============================================");
            switch (menu) {
                case 1:
                    while (true) {
                        System.out.print("Masukkan nama: ");
                        nama = ozo.nextLine();
                        
                        while (true){
                            System.out.print("Masukkan baris: ");
                            baris = ozo.nextInt();
                            System.out.print("Masukkan kolom: ");
                            kolom = ozo.nextInt();
                            ozo.nextLine();

                            if (baris > 0 && baris <= penonton.length && kolom > 0 && kolom <= penonton[0].length) {        
                                if (penonton[baris-1][kolom-1] == null) {
                                    penonton[baris-1][kolom-1] = nama;
                                    System.out.println("Data penonton berhasil disimpan!");
                                    break;
                                } else {
                                    System.out.println("Kursi sudah terisi. Silahkan input lagi!");   
                                }
                            } else {
                                System.out.println("Nomor baris atau kolom tidak tersdia. Silahkan input ulang!");
                            }
                        }

                        System.out.print("Input penonton lainnya? (y/n): ");
                        pilihan = ozo.nextLine();

                        if (pilihan.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                    break;
                case 2:
                    System.out.println();
                    System.out.println("==================== DATA PENONTON ====================");
                   for (int i = 0; i < penonton.length; i++) {
                        String[] banyakPenonton = new String[penonton[i].length];
                        for (int j = 0; j < penonton[i].length; j++) {
                            banyakPenonton[j] = (penonton[i][j] == null) ? "***" : penonton[i][j];
                        }
                        System.out.println("Panjang baris ke-" + (i + 1) + ": " + String.join(", ", banyakPenonton));
                    }
                    System.out.println("=======================================================");
                    break;
                case 3:
                    System.out.println("PROGRAM BERAKHIR");
                    kondisi = true;
                    break;
                default:
                    System.out.println("Menu yang dimasukkan salah! Lakukan input ulang!");
                    break;
            }
        }
        ozo.close();
    }
}
