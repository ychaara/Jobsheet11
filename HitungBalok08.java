import java.util.Scanner;
public class HitungBalok08 {
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = tinggi * a * b;
        return volume;
    }
    static int hitungLuasPermukaan(int pnjg, int lbr, int tng) {
        int luasPermukaan = 2 * (pnjg * lbr + pnjg * tng + lbr * tng);
        return luasPermukaan;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, Vol, Lp;

        System.out.print("Masukkan panjang: ");
        p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        l = input.nextInt();

        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();

        L = hitungLuas(p, l);
        Vol = hitungVolume(t, p, l);
        Lp = hitungLuasPermukaan(p, l, t);

        System.out.println("Luas: " + L);
        System.out.println("Volume: " + Vol);
        System.out.println("Luas Permukaan: " + Lp);

        input.close();
    }
}
