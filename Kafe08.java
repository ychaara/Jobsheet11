import java.util.Scanner;

public class Kafe08 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pemebelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman!");
        }
        System.out.println("=====MENU RESTO KAFE=====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 10,000");
        System.out.println("=========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga08(int pilihMenu, int banyakItem) {
        int[] hargaItem = { 15000, 20000, 22000, 12000, 10000, 18000 };
        int hargaTotal = hargaItem[pilihMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nama pelanggan: ");
        String namaPelanggan = input.nextLine();
        System.out.print("Apakah Anda member? (y/n): ");
        String status = input.next();
        boolean isMember = status.equalsIgnoreCase("y");
        System.out.print("Masukkan jam kunjungan (0-23): ");
        int jamKunjung = input.nextInt();
        
        Menu(namaPelanggan, isMember, jamKunjung);
        System.out.print("\n Masukkan nomor menu yang ingin Anda pesan: ");
        int pilihMenu = input.nextInt();
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = input.nextInt();
        int totalBayar = hitungTotalHarga08(pilihMenu, banyakItem);
        System.out.println("Total harga: Rp " + totalBayar);

        input.close();
    }
}