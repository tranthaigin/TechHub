package Utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=TechHub;encrypt=true;trustServerCertificate=true;";
    private static final String USER = "sa"; // đổi theo SQL Server của qt
    private static final String PASSWORD = "123"; // đổi theo SQL Server của qt

    static {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void close(Connection conn) {
        if(conn != null) {
            try { conn.close(); } catch(SQLException e) { e.printStackTrace(); }
        }
    }
}
