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

    public static int hitungDiskon(int total, String kodePromo, boolean isMember){
        int diskon = 0;

        if (kodePromo.equals("DISKON50")) {
            diskon = total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon = total * 30 / 100;
        } else {
            System.out.println("Kode promo tidak valid!");
        }

        if (isMember) {
            diskon += total * 10 / 100;
        }

        return diskon;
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
        
        System.out.print("Berapa jenis menu yang ingin dipesan: ");
        int jumlahPesanan = ozo.nextInt();

        int totalBayar = 0;

        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.print("Masukkan nomor menu ke-" + (i+1) + ": ");
            int pilihanMenu = ozo.nextInt();

            if (pilihanMenu >= 1 && pilihanMenu <= 6) {
                System.out.print("Masukkan jumlah item pesanan: ");
                int banyakItem = ozo.nextInt();

                totalBayar += hitungTotalHarga22(pilihanMenu, banyakItem);    
            } else {
                System.out.println("Menu tidak tersedia!");
            }
        }

        ozo.nextLine();
        
        System.out.print("Masukkan kode promo: ");
        String kodePromo = ozo.nextLine();

        int totalDiskon = hitungDiskon(totalBayar, kodePromo, isMember);
        int totalAkhir = totalBayar - totalDiskon;

        System.out.println("Total harga awal: Rp." + totalBayar);
        System.out.println("Total diskon: Rp." + totalDiskon);
        System.out.println("Total akhir anda: Rp." + totalAkhir);
        
        ozo.close();
    }
}
