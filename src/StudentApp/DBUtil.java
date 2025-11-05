package StudentApp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    private static final String URL = "jdbc:mysql://localhost:3306/Java521";
    private static final String USER = "root";
    private static final String PASSWORD = "329529";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

//Connection conn = DBUtil.getConnection(); (соединение с базой)