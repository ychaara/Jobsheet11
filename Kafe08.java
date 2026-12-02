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

    public static int pesanMenu(Scanner input) {
        int totalBayar = 0;
        String lanjut;

        do {
            System.out.print("\nMasukkan nomor menu: ");
            int pilihMenu = input.nextInt();
            if (pilihMenu < 1 || pilihMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item: ");
                int banyakItem = input.nextInt();
                int subtotal = hitungTotalHarga08(pilihMenu, banyakItem);
                totalBayar += subtotal;
                System.out.println("Subtotal: Rp " + subtotal);
            }
            System.out.print("Apakah ingin memesan menu lain? (y/n): ");
            lanjut = input.next();
        } while (lanjut.equalsIgnoreCase("y"));
        return totalBayar;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskon += total * 50 / 100;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskon += total * 30 / 100;
        } else if (!kodePromo.equalsIgnoreCase("TIDAK")) {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            diskon += total * 10 / 100;
        }
        return diskon;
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
        int totalBayar = pesanMenu(input);

        System.out.print("Masukkan kode promo (atau TIDAK): ");
        String kodePromo = input.next();
        int diskon = hitungDiskon(totalBayar, kodePromo, isMember);
        int totalAkhir = totalBayar - diskon;

        System.out.println("Total bayar: Rp " + totalBayar);
        System.out.println("Diskon: Rp " + diskon);
        System.out.println("Total akhir yang harus dibayar: Rp " + totalAkhir);
        
        input.close();
    }
}