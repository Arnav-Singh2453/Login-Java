package org.example.login;

import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.sql.*;


@WebServlet("/hello-servlet")
public class HelloServlet extends HttpServlet {


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
                String uname = request.getParameter("uname");
                String passw = request.getParameter("pass");
                Connection connect=null;
                PrintWriter out =response.getWriter();
        try {

            connect = DBUtil.getConnection();
            String sql = "select * from userinfo where name = ?";
            PreparedStatement smt = connect.prepareStatement(sql);
            smt.setString(1,uname);
            ResultSet rs = smt.executeQuery();

            if(rs.next()){
                if(rs.getString(2).equals(passw)){
                        response.sendRedirect("./index1.jsp");
                }
                else {
                    request.setAttribute("msg","Wrong password try again");
                    request.getRequestDispatcher("./index.jsp").forward(request,response);
                }
            }
            else{
                request.setAttribute("msg","Wrong username try again");
                request.getRequestDispatcher("./index.jsp").forward(request,response);

            }

        } catch (SQLException | ServletException e) {
            System.out.println("error" + e.getMessage());;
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