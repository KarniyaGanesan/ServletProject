package PageRedirectionTask;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/logo")
public class RegisterServletPage extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

        String username = req.getParameter("username");
        String useremail = req.getParameter("useremail");
        String userpassword = req.getParameter("userpassword");

        try {
            ConnectionToDB db = new ConnectionToDB();
            db.insertValuesintoDB(username, useremail, userpassword);

            req.getRequestDispatcher("SuceedRegisterForm.html").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }


    }

}
