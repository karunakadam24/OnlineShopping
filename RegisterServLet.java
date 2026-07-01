package com.shop;

import java.io.*;
import java.sql.*;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


@WebServlet("/RegisterServLet")

public class RegisterServLet extends HttpServlet{


protected void doPost(HttpServletRequest req,HttpServletResponse res)
throws IOException{


String name=req.getParameter("name");
String email=req.getParameter("email");
String mobile=req.getParameter("mobile");
String password=req.getParameter("password");
String address=req.getParameter("address");


try{


Connection con=DBConnection.getConnection();


PreparedStatement ps=con.prepareStatement(
"insert into users(name,email,mobile,password,address) values(?,?,?,?,?)");


ps.setString(1,name);
ps.setString(2,email);
ps.setString(3,mobile);
ps.setString(4,password);
ps.setString(5,address);


ps.executeUpdate();


res.sendRedirect("Login.html");


}
catch(Exception e){

e.printStackTrace();

}


}

}