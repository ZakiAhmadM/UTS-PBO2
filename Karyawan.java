package PenilaianKaryawan;

public class Karyawan {
    private String nama;
    private double kehadiran;
    private double produktivitas;
    private double sikap;

    public Karyawan(String nama, double kehadiran, double produktivitas, double sikap) {
        this.nama = nama;
        this.kehadiran = kehadiran;
        this.produktivitas = produktivitas;
        this.sikap = sikap;
    }

    public double hitungTotal() {
        PenilaianStrategy s1 = PenilaianFactory.create("kehadiran");
        PenilaianStrategy s2 = PenilaianFactory.create("produktivitas");
        PenilaianStrategy s3 = PenilaianFactory.create("sikap");

        return s1.hitungNilai(kehadiran)
             + s2.hitungNilai(produktivitas)
             + s3.hitungNilai(sikap);
    }

    public String kategori(double total) {
        if (total >= 80) return "Sangat Baik";
        if (total >= 60) return "Baik";
        return "Kurang";
    }

    public void tampilkan() {
        double total = hitungTotal();

        System.out.println("\n=== HASIL PENILAIAN ===");
        System.out.println("Nama: " + nama);
        System.out.println("Total Nilai: " + total);
        System.out.println("Kategori: " + kategori(total));
    }
}