import java.util.Date;

public class Appointment {
    private int idAppointment;
    private Date tanggalPemeriksaan;
    private String keluhan;
    private String statusPemeriksaan;

    public Appointment(int idAppointment, Date tanggalPemeriksaan,
                       String keluhan, String statusPemeriksaan) {
        this.idAppointment = idAppointment;
        this.tanggalPemeriksaan = tanggalPemeriksaan;
        this.keluhan = keluhan;
        this.statusPemeriksaan = statusPemeriksaan;
    }

    public void tampilkanAppointment() {
        System.out.println("ID Appointment : " + idAppointment);
        System.out.println("Keluhan : " + keluhan);
        System.out.println("Status : " + statusPemeriksaan);
    }
}