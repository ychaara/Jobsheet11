import java.util.Scanner;

public class KubusLimas08 {
    static int luasPersegi(int s) {
        int lp = s * s;
        return lp;
    }

    static int volumeKubus(int s) {
        int vk = s * s * s;
        return vk;
    }

    static int luasPermukaanKubus(int s) {
        int lpk = 6 * (s * s);
        return lpk;
    }

    static double volumeLimasPersegi(int s, int t) {
        int luasAlas = luasPersegi(s);
        int vlp = (luasAlas * t) / 3;
        return vlp;
    }

    static void menu(Scanner input) {
        int pilihan, s, t;

        do {
            System.out.println("\n=== MENU PERHITUNGAN ===");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("\nMasukkan panjang sisi: ");
                    s = input.nextInt();
                    System.out.print("Luas Persegi: " + luasPersegi(s));
                    break;
                case 2:
                    System.out.print("\nMasukkan panjang sisi: ");
                    s = input.nextInt();
                    System.out.print("Volume Kubus: " + volumeKubus(s));
                    break;
                case 3:
                    System.out.print("\nMasukkan panjang sisi: ");
                    s = input.nextInt();
                    System.out.print("Luas Permukaan Kubus: "
                            + luasPermukaanKubus(s));
                    break;
                case 4:
                    System.out.print("\nMasukkan panjang sisi alas: ");
                    s = input.nextInt();
                    System.out.print("Masukkan tinggi limas: ");
                    t = input.nextInt();
                    System.out.print("Volume Limas Persegi: "
                            + volumeLimasPersegi(s, t));
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
            }
        } while (pilihan != 0);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        menu(input);
        input.close();
    }
}
