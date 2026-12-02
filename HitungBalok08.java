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
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, Vol;

        System.out.print("Masukkan panjang: ");
        p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        l = input.nextInt();

        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();

        L = hitungLuas(p, l);
        Vol = hitungVolume(t, p, l);

        System.out.println("Luas permukaan: " + L);
        System.out.println("Volume: " + Vol);

        input.close();
    }
}
