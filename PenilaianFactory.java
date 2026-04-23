package PenilaianKaryawan;

public class PenilaianFactory {

    public static PenilaianStrategy create(String jenis) {
        switch (jenis.toLowerCase()) {
            case "kehadiran":
                return new PenilaianKehadiran();
            case "produktivitas":
                return new PenilaianProduktivitas();
            case "sikap":
                return new PenilaianSikap();
            default:
                throw new IllegalArgumentException("Jenis tidak valid");
        }
    }
}