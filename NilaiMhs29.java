import java.util.Scanner;

public class NilaiMhs29 {
    
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas){
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }
    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String status;
        int jmlMahasiswa = 0, jmlLulus = 0, jmlTidakLulus = 0;
        char lanjut;
        double kuis, uts, uas, totalTugas, rataTugas, na;
        double[] tugas = new double[5];

        do {
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = sc.nextLine();

            do {
                System.out.print("Masukkan nilai kuis (0-100): ");
                kuis = sc.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid! Masukkan ulang (0-100).");
                }
            } while (kuis < 0 || kuis > 100);
            do {
                System.out.print("Masukkan nilai UTS (0-100): ");
                uts = sc.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid! Masukkan ulang (0-100).");
                }
            } while (uts < 0 || uts > 100);
            do {
                System.out.print("Masukkan nilai UAS (0-100): ");
                uas = sc.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid! Masukkan ulang (0-100).");
                }
            } while (uas < 0 || uas > 100);
            totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                do {
                    System.out.print("Masukkan nilai Tugas ke-" + (i + 1) + " (0-100): ");
                    tugas[i] = sc.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid! Masukkan ulang (0-100).");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);
                totalTugas += tugas[i];
            }
            rataTugas = totalTugas / 5;
            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(na);

            System.out.println("\nNama Mahasiswa: " + nama);
            System.out.println("Nilai Akhir: " + na);
            System.out.println("Status: " + status);

            jmlMahasiswa++;
            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }
            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = sc.next().charAt(0);
            sc.nextLine();
        } while (lanjut == 'y' || lanjut == 'Y');

        System.out.println("\nJumlah Mahasiswa: " + jmlMahasiswa);
        System.out.println("Jumlah Lulus: " + jmlLulus);
        System.out.println("Jumlah Tidak Lulus: " + jmlTidakLulus);
        sc.close();
    }
}
