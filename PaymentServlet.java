package com.shop;


import java.io.*;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


@WebServlet("/PaymentServlet")

public class PaymentServlet extends HttpServlet{


protected void doPost(
HttpServletRequest req,
HttpServletResponse res)
throws IOException{


String method=req.getParameter("method");


PrintWriter out=res.getWriter();


out.println("<h1>");
out.println("Payment Successful");
out.println("</h1>");

out.println("Payment Method : "+method);


}

}