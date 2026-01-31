package ReqResUserbasedTask;


import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

@WebServlet("/regform")
public class RegisterDetails  extends HttpServlet {

    private static ArrayList<MemberDetails> memberList = new ArrayList<>();


    public void doPost(HttpServletRequest req , HttpServletResponse res){  // cli - ser


        for(int i=1;i<=3;i++) {
            String username =  req.getParameter("username" + i );
            String email =  req.getParameter("email"+ i );
            String age = req.getParameter("age"+ i );
            String mobile =  req.getParameter("mobile"+ i );


            if(username != null && !username.isEmpty()){
                MemberDetails m = new MemberDetails( username,  email,  age,  mobile);
                memberList.add(m);

                System.out.println("Username :" + username);
                System.out.println("Email :" + email);
                System.out.println("Age :" + age);
                System.out.println("Mobileno :" + mobile);
            }
        }

    }

    public void doGet(HttpServletRequest reqq , HttpServletResponse ress) throws IOException {
        ress.setContentType("application/json");
        PrintWriter out =  ress.getWriter();

        out.print("{\"members\":[");


        for (int i = 0; i < memberList.size(); i++) {
            MemberDetails m = memberList.get(i);

            out.print("{");
            out.print("\"username\":\"" + m.getUsername() + "\",");
            out.print("\"email\":\"" + m.getEmail() + "\",");
            out.print("\"age\":" + m.getAge() + ",");
            out.print("\"mobile\":" + m.getMobileno());
            out.print("}");

            if (i < memberList.size() - 1) {
                out.print(",");
            }
        }

        out.print("]}");

    }

}
