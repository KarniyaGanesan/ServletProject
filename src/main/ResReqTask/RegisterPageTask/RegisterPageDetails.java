package RegisterPageTask;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/details")
public class RegisterPageDetails  extends HttpServlet {

    protected void doGet(HttpServletRequest req , HttpServletResponse res) throws IOException {
          res.setContentType("text/html");
          res.getWriter().println("<!DOCTYPE html>\n" +
                  "<html lang=\"en\">\n" +
                  "<head>\n" +
                  "    <meta charset=\"UTF-8\">\n" +
                  "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                  "    <title>Document</title>\n" +
                  "<link rel=\"icon\" href=\"images/movie-icon.webp\">\n" +
                  "</head>\n" +
                  "<body>\n" +
                  "    \n" +
                  "\n" +
                  "\n" +
                  "<h1>Register Form</h1>\n" +
                  "\n" +
                  "<form action=\"registerform\" method=\"post\">\n" +
                  "\n" +
                  "  <h3>Member</h3>\n" +
                  "  <label>Username</label>\n" +
                  "  <input type=\"text\" name=\"username\">\n" +
                  "\n" +
                  "  <label>Email</label>\n" +
                  "  <input type=\"email\" name=\"useremail\">\n" +
                  "\n" +
                  "  <label>Password</label>\n" +
                  "  <input type=\"text\" name=\"userpassword\">\n" +
                  "\n" +
                  "  <br><br>\n" +
                  "  <button type=\"submit\">Register All</button>\n" +
                  "\n" +
                  "</form>\n" +
                  "</body>");


    }



}
