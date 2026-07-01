package com.shop;


import java.io.*;
import java.sql.*;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


@WebServlet("/LoginServlet")

public class LoginServlet extends HttpServlet{


protected void doPost(HttpServletRequest req,HttpServletResponse res)
throws IOException{


String email=req.getParameter("email");

String password=req.getParameter("password");


try{


Connection con=DBConnection.getConnection();


PreparedStatement ps=
con.prepareStatement(
"select * from users where email=? and password=?");


ps.setString(1,email);
ps.setString(2,password);


ResultSet rs=ps.executeQuery();



if(rs.next()){

res.sendRedirect("Home.html");

}
else{

res.getWriter().println("Invalid Login");

}


}
catch(Exception e){

e.printStackTrace();

}


}

}