package PageRedirectionTask;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/loginpage")
public class LoginPageServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req , HttpServletResponse res) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("userpassword");

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        try (Connection con = ConnectionToDB.Connection();
             PreparedStatement pre = con.prepareStatement(
                     "SELECT * FROM RegisterDetails WHERE username = ? AND userpassword = ?")) {

            pre.setString(1, username);
            pre.setString(2, password);

            ResultSet resu = pre.executeQuery();

            if(resu.next()) {
                req.getRequestDispatcher("LSuccessfulPage.html").forward(req, res);
            } else {
                req.getRequestDispatcher("LFailedPage.html").forward(req, res);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
