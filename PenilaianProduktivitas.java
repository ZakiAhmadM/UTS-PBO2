package PenilaianKaryawan;

public class PenilaianProduktivitas implements PenilaianStrategy {
    public double hitungNilai(double nilai) {
        return nilai * 0.5;
    }
}