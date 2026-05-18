import java.util.Date;

public class Payment {
    private int idPayment;
    private Date tanggalBayar;
    private double totalBayar;
    private String statusPembayaran;

    public Payment(int idPayment, Date tanggalBayar,
                   double totalBayar, String statusPembayaran) {
        this.idPayment = idPayment;
        this.tanggalBayar = tanggalBayar;
        this.totalBayar = totalBayar;
        this.statusPembayaran = statusPembayaran;
    }

    public void tampilkanPembayaran() {
        System.out.println("ID Payment : " + idPayment);
        System.out.println("Total Bayar : " + totalBayar);
        System.out.println("Status Pembayaran : " + statusPembayaran);
    }
}