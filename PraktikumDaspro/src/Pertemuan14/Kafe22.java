package Pertemuan14;
import java.util.Scanner;

public class Kafe22 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman."); 
        }
        
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==============================");
        System.out.println("Silahkan pilih menu yang Anda pilih.");
    }

    public static int hitungTotalHarga22(int pilihanMenu, int banyakItem){
        int[] hargaItem = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItem[pilihanMenu-1] * banyakItem;
        return hargaTotal;

    }

    public static void main(String[] args) {
        Scanner ozo = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String namaPelanggan = ozo.nextLine(); 
        System.out.print("Apakah pelanggan member? (true/false): ");
        boolean isMember = ozo.nextBoolean();
        System.out.print("Total jam kunjung: ");
        int jamKunjung = ozo.nextInt();

        Menu(namaPelanggan, isMember, jamKunjung);

        System.out.println();
        System.out.print("Masukkan nomor menu yang ingin dipesan: ");
        int pilihanMenu = ozo.nextInt();
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = ozo.nextInt();

        int totalBayar = hitungTotalHarga22(pilihanMenu, banyakItem);
        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);

        ozo.close();
    }
}
