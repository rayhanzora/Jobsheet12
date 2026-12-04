import java.util.Scanner;

public class Pegawai_29 {
    public static int cariJamTerbanyak(int[] jamPegawai) {
        int maxJam = jamPegawai[0];
        for (int j = 0; j < jamPegawai.length; j++) {
            if (jamPegawai[j] > maxJam) {
                maxJam = jamPegawai[j];
            }
        }
        return maxJam;
    }
    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jmlPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jmlPegawai];
        int[][] jamKerja = new int[jmlPegawai][5];

        for (int i = 0; i < jmlPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();
            for (int j = 0; j < 5; j++) {
                int jam;
                do {
                    System.out.print(" Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    jam = sc.nextInt();
                    if (jam < 0 || jam > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jam < 0 || jam > 12);
                jamKerja[i][j] = jam;
            }
            sc.nextLine();
        }

        System.out.println("\n=== Rekap Jam Kerja Per Pegawai ===");
        for (int i = 0; i < jmlPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println(nama[i] + " Total: " + totalJam + " jam , Terbanyak: " + jamTerbanyak + " jam , Status: " + status);
        }

        System.out.println("\n=== Rekap Total Jam Kerja Per Hari ===");
        int maxTotalHari = -1;
        int hariTertinggi = 0;

        for (int j = 0; j < 5; j++) {
            int totalHari = 0;
            for (int i = 0; i < jmlPegawai; i++) {
                totalHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalHari + " jam");
            if (totalHari > maxTotalHari) {
                maxTotalHari = totalHari;
                hariTertinggi = j + 1;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi adalah hari " + hariTertinggi );
        sc.close();
    }
}
