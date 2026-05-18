public class Dokter extends Person {
    private String spesialisasi;

    public Dokter(String nama, String alamat, String nomorTelepon, String spesialisasi) {
        super(nama, alamat, nomorTelepon);
        this.spesialisasi = spesialisasi;
    }

    public void mendiagnosis() {
        System.out.println("Dokter sedang mendiagnosis pasien.");
    }

    public void membuatResep() {
        System.out.println("Dokter membuat resep obat.");
    }

    public String getSpesialisasi() {
        return spesialisasi;
    }
}