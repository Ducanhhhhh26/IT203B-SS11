package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectMySQL {
    // Đổi kiểu trả về ở đây thành Connection
    public static Connection connectMySQL() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Thay "db1" bằng tên database bạn vừa tạo trong MySQL Workbench
            // Thay "123456" bằng mật khẩu root của bạn
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db1", "root", "123456");
            System.out.println("Kết nối thành công!");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }

    public static void main(String[] args) {
        Connection connection = connectMySQL();
        if (connection != null) {
            System.out.println("Đối tượng Connection: " + connection);
        } else {
            System.out.println("Kết nối thất bại!");
        }
    }
}
