package org.example.login;

import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.sql.*;
@WebServlet(value = "/signup")
public class signup extends HttpServlet{

        public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException{
            String uname = request.getParameter("uname");
            String passw = request.getParameter("pass");
            Connection connect=null;
            PrintWriter out =response.getWriter();;
            try {

                connect = DBUtil.getConnection();
                String sql = "select * from userinfo where name=?";

                PreparedStatement smt = connect.prepareStatement(sql);
                smt.setString(1,uname);
                ResultSet rs = smt.executeQuery();
                if(rs.next()){
                        request.setAttribute("msg","Username is already taken");
                        request.getRequestDispatcher("./signup.jsp").forward(request,response);

                }
                else{
                   sql = "insert into userinfo values(?,?)";
                   smt = connect.prepareStatement(sql);
                   smt.setString(1,uname);
                   smt.setString(2,passw);
                   int x = smt.executeUpdate();
                   if(x>0){
                       request.setAttribute("msg","User registered successfully login now");
                       request.getRequestDispatcher("./index.jsp").forward(request,response);
                   }else{

                       request.setAttribute("msg","some error try again");
                       request.getRequestDispatcher("./signup.jsp").forward(request,response);
                   }
                }

            } catch ( SQLException | ServletException e) {
                System.out.println(e.getMessage());
            }
            finally {
                out.close();
                try {
                    connect.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }

}
