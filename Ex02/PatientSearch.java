package Ex02;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientSearch {
    public static void main(String[] args) {
        // Input từ người dùng (giả lập)
        String userInput = "' OR '1'='1"; // thử inject cũng KHÔNG ảnh hưởng

        // Thông tin kết nối DB (ví dụ)
        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String username = "root";
        String password = "Ducanh2403@";

        try {
            // 1. Kết nối database
            Connection connection = DriverManager.getConnection(url, username, password);

            // 2. Tạo câu SQL với placeholder (?)
            String sql = "SELECT * FROM patients WHERE name = ?";

            // 3. Tạo PreparedStatement
            PreparedStatement ps = connection.prepareStatement(sql);

            // 4. Gán giá trị cho dấu ?
            ps.setString(1, userInput);

            // 5. Thực thi query
            ResultSet rs = ps.executeQuery();

            // 6. Xử lý kết quả
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");

                System.out.println("ID: " + id + " | Name: " + name);
            }

            // 7. Đóng tài nguyên
            rs.close();
            ps.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}