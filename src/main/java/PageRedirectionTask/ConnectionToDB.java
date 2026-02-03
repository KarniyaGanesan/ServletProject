package PageRedirectionTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConnectionToDB {

    public static Connection Connection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        String url = "jdbc:mysql://localhost:3306/RegisterFormDetails";
        String username = "root";
        String password = "K@2530";
        return DriverManager.getConnection(url, username, password);
    }


    public void  insertValuesintoDB(String username, String useremail, String userpassword) throws SQLException {

        Connection con = Connection();

        String query = "insert into RegisterDetails (username, useremail, userpassword) VALUES (?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, username);
        ps.setString(2, useremail);
        ps.setString(3, userpassword);

        ps.executeUpdate();


    }

}
