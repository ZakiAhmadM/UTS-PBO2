package PenilaianKaryawan;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM PENILAIAN KARYAWAN ===");

        System.out.print("Nama: ");
        String nama = input.nextLine();

        double kehadiran = inputNilai(input, "Kehadiran");
        double produktivitas = inputNilai(input, "Produktivitas");
        double sikap = inputNilai(input, "Sikap");

        Karyawan karyawan = new Karyawan(nama, kehadiran, produktivitas, sikap);
        karyawan.tampilkan();
    }

    public static double inputNilai(Scanner input, String jenis) {
        double nilai;
        while (true) {
            System.out.print("Nilai " + jenis + " (0-100): ");
            nilai = input.nextDouble();

            if (nilai >= 0 && nilai <= 100) return nilai;
            System.out.println("Input harus 0-100!");
        }
    }
}