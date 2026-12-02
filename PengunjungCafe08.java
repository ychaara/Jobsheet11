public class PengunjungCafe08 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
    int total = 0;

    for (int nilai : harga) {
        total += nilai;
    }

    return total;
}
    public static void main(String[] args) {
        daftarPengunjung(5, "Ali", "Budi", "Citra");

        int total = hitungTotalBelanja(10000);
        int total0 = hitungTotalBelanja(10000, 15000, 20000);
        int total1 = hitungTotalBelanja(10000, 15000, 20000, 5000, 25000);
        
        System.out.println("TOTAL BELANJA");
        System.out.println("Total 1 harga: Rp " + total);
        System.out.println("Total 3 harga: Rp " + total0);
        System.out.println("Total 5 harga: Rp " + total1);
    }
}
