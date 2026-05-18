public class Pasien extends Person {
    private String nomorPasien;

    public Pasien(String nama, String alamat, String nomorTelepon, String nomorPasien) {
        super(nama, alamat, nomorTelepon);
        this.nomorPasien = nomorPasien;
    }

    public void membuatJanji() {
        System.out.println("Pasien membuat janji pemeriksaan.");
    }

    public String getNomorPasien() {
        return nomorPasien;
    }
}