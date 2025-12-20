package memo.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URL = "jdbc:mariadb://localhost:3306/memo";
    private static final String USER = "root";
    private static final String PASSWORD = "1111";  // 네 비번

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
