package Ex05.Model;

import java.sql.Date;

public class Appointment {
    private int id;
    private String patientName;
    private Date appointmentDate; // Dùng java.sql.Date để tương thích JDBC
    private String doctorName;
    private String status;

    // Constructors
    public Appointment() {}
    public Appointment(String patientName, Date appointmentDate, String doctorName, String status) {
        this.patientName = patientName;
        this.appointmentDate = appointmentDate;
        this.doctorName = doctorName;
        this.status = status;
    }

    // Getters và Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public Date getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(Date appointmentDate) { this.appointmentDate = appointmentDate; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("ID: %d | BN: %-15s | Ngày: %s | BS: %-15s | TT: %s",
                id, patientName, appointmentDate, doctorName, status);
    }
}
