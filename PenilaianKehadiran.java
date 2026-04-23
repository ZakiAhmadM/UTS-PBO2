package PenilaianKaryawan;

public class PenilaianKehadiran implements PenilaianStrategy {
    public double hitungNilai(double nilai) {
        return nilai * 0.3;
    }
}