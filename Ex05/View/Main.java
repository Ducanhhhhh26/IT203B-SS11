package Ex05.View;


import Ex05.Model.Appointment;
import Ex05.repository.AppointmentRepository;

import java.sql.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AppointmentRepository repo = new AppointmentRepository();

        // 1. Thêm mới
        System.out.println("--- Đang thêm lịch khám ---");
        Appointment newApp = new Appointment("Nguyen Van A", Date.valueOf("2026-03-25"), "Dr. Strange", "Confirmed");
        repo.addAppointment(newApp);

        // 2. Hiển thị danh sách
        System.out.println("--- Danh sách lịch khám hiện tại ---");
        List<Appointment> list = repo.getAllAppointments();
        for (Appointment a : list) {
            System.out.println(a);
        }

        // 3. Xóa thử một lịch khám (ví dụ ID số 1)
        // repo.deleteAppointment(1);
    }
}
