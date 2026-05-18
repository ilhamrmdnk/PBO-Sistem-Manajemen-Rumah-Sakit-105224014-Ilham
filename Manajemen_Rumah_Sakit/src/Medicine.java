public class Medicine {
    private String namaObat;
    private int dosis;

    public Medicine(String namaObat, int dosis) {
        this.namaObat = namaObat;
        this.dosis = dosis;
    }

    public void tampilkanObat() {
        System.out.println("Nama Obat : " + namaObat);
        System.out.println("Dosis : " + dosis);
    }
}