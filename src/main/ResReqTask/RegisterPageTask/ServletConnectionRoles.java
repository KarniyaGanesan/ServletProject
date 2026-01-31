package RegisterPageTask;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import RegisterPageTask.ConnectionRole;


public class ServletConnectionRoles extends HttpServlet {


    protected void doPost(HttpServletRequest req , HttpServletResponse res ) throws IOException {


        ServletConfig config = getServletConfig(); // get servlet config
        String dbUser = config.getInitParameter("dbUser");
        String dbPass = config.getInitParameter("dbPassword");


       String username =  req.getParameter("username");
        String useremail = req.getParameter("useremail");
        String userpassword = req.getParameter("userpassword");

        System.out.println("Username :" +username);
        System.out.println("Email :" +useremail);
        System.out.println("Password :" +userpassword);



try {
    Connection con = ConnectionRole.getConnection(dbUser, dbPass);

    String query = "INSERT INTO PersonDetails (username, useremail, userpassword) VALUES (?, ?, ?)";

    PreparedStatement ps = con.prepareStatement(query);
    ps.setString(1, username);
    ps.setString(2, useremail);
    ps.setString(3, userpassword);

    int result = ps.executeUpdate();
    System.out.println("Insert with PreparedStatement applied .. " + result);


}
catch (SQLException e) {
    e.printStackTrace();

    res.setContentType("text/html");
    res.getWriter().println("<h2>Registration Successful</h2>");

}
        }



        /*   -- By using list convert to Json

    List<PersonDetails> emp = new ArrayList<>();

    public void loadFromDB() {
        try {
            Connection con = ConnectionRole.Connection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM PersonDetails");

            while (rs.next()) {
                PersonDetails p = new PersonDetails();
                p.setUsername(rs.getString("username"));
                p.setUseremail(rs.getString("useremail"));
                p.setUserpassword(rs.getString("userpassword"));
                emp.add(p);
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        loadFromDB();

        StringBuilder jsonres = new StringBuilder("{ \"persons\" : [ ");

        int last = emp.size() - 1;

        for (int i = 0; i < emp.size(); i++) {
            PersonDetails em = emp.get(i);

            String line = String.format(
                    "{\"username\": \"%s\", \"email\": \"%s\", \"password\": \"%s\"}",
                     em.getUsername(), em.getUseremail(), em.getUserpassword()
            );

            if (i == last) {
                jsonres.append(line);
            } else {
                jsonres.append(line).append(",");
            }
        }

        jsonres.append(" ] }");

        res.setContentType("application/json");
        PrintWriter out = res.getWriter();
        out.println(jsonres.toString());
    }  */


    // No use ArrayList ..and also use init param

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        ServletConfig config = getServletConfig(); // get servlet config
        String dbUser = config.getInitParameter("dbUser");
        String dbPass = config.getInitParameter("dbPassword");

        StringBuilder jsonres = new StringBuilder("{ \"persons\" : [ ");

        try {
            Connection con = ConnectionRole.getConnection(dbUser, dbPass);;
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM PersonDetails");

            while (rs.next()) {

                if (jsonres.length() > "{ \"persons\" : [ ".length()) {
                    jsonres.append(",");
                }

                String line = String.format(
                        "{\"username\": \"%s\", \"email\": \"%s\", \"password\": \"%s\"}",
                        rs.getString("username"),
                        rs.getString("useremail"),
                        rs.getString("userpassword")
                );

                jsonres.append(line);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        jsonres.append(" ] }");

        res.setContentType("application/json");
        PrintWriter out = res.getWriter();
        out.println(jsonres.toString());
    }

}




