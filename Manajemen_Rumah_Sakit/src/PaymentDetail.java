public class PaymentDetail {
    private String deskripsi;
    private double biaya;

    public PaymentDetail(String deskripsi, double biaya) {
        this.deskripsi = deskripsi;
        this.biaya = biaya;
    }

    public void tampilkanDetail() {
        System.out.println("Deskripsi : " + deskripsi);
        System.out.println("Biaya : " + biaya);
    }
}