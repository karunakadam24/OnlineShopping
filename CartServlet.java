package com.shop;


import java.io.*;
import java.sql.*;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


@WebServlet("/CartServlet")

public class CartServlet extends HttpServlet{


protected void doPost(HttpServletRequest req,HttpServletResponse res)
throws IOException{


String product=req.getParameter("product");

int price=Integer.parseInt(
req.getParameter("price"));


int qty=Integer.parseInt(
req.getParameter("qty"));



try{


Connection con=DBConnection.getConnection();


PreparedStatement ps=
con.prepareStatement(
"insert into cart(product,price,quantity) values(?,?,?)");


ps.setString(1,product);
ps.setInt(2,price);
ps.setInt(3,qty);


ps.executeUpdate();


res.sendRedirect("Cart.html");


}
catch(Exception e){

e.printStackTrace();

}


}

}