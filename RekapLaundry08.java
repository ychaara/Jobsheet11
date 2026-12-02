import java.util.Scanner;

public class RekapLaundry08 {
    static Scanner input = new Scanner(System.in);
    static String[] layanan;
    static int[] harga;
    static String[] hari = {
            "Senin", "Selasa", "Rabu",
            "Kamis", "Jumat", "Sabtu"
    };

    static void inputData(int[][] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat Hari ke-" + (j + 1) + ": ");
                data[i][j] = input.nextInt();
            }
        }
    }

    static void tampilData(int[][] data) {
        System.out.println("\n REKAP DATA LAUNDRY ");

        System.out.printf("%-18s", "Layanan");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%10s", "Hari-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTerbanyak(int[][] data) {
        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeksTerbesar)) {

                indeksTerbesar = i;
            }
        }

        System.out.println("\nLayanan dengan total cucian tertinggi:");
        System.out.println("Nama layanan: " + layanan[indeksTerbesar]);
        System.out.println("Total berat: "
                + totalPerLayanan(data, indeksTerbesar) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int indeksTerbesar = 0;
        int totalTerbesar = 0;

        for (int i = 0; i < data.length; i++) {
            totalTerbesar += data[i][0];
        }
        for (int j = 1; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > totalTerbesar) {
                totalTerbesar = total;
                indeksTerbesar = j;
            }
        }
        return indeksTerbesar;
    }

    static void hitungPendapatan(int[][] data) {
        int totalPendapatan = 0;
        System.out.println("\nPENDAPATAN LAUNDRY");

        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];

            System.out.println(layanan[i] + ": Rp" + pendapatan);

            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int n = input.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int m = input.nextInt();
        layanan = new String[n];
        harga = new int[n];
        int[][] data = new int[n][m];

        for (int i = 0; i < n; i++) {
            input.nextLine();
            System.out.print("\nNama layanan ke-" + (i + 1) + ": ");
            layanan[i] = input.nextLine();
            System.out.print("Harga per kg: ");
            harga[i] = input.nextInt();
        }
        inputData(data);
        tampilData(data);

        System.out.println("\nTOTAL PER LAYANAN");
        for (int i = 0; i < n; i++) {
            System.out.println(layanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }
        layananTerbanyak(data);
        int hari = hariTersibuk(data);

        System.out.println("\nHari tersibuk: Hari ke-" + (hari + 1));
        hitungPendapatan(data);

        input.close();
    }
}