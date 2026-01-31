package RegisterPageTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionRole {


    public static Connection getConnection(String dbUser, String dbPass) throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // load MySQL driver
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        String url = "jdbc:mysql://localhost:3306/RegisterFormDetails";
        return DriverManager.getConnection(url, dbUser, dbPass);
    }
}
