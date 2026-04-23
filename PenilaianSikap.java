package PenilaianKaryawan;

public class PenilaianSikap implements PenilaianStrategy {
    public double hitungNilai(double nilai) {
        return nilai * 0.2;
    }
}