package com.shoppingcart.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class ViewCartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Cookie[] cookies = request.getCookies();

        response.setContentType("text/html");
        response.getWriter().println("<h2>Your Shopping Cart Items:</h2>");

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                response.getWriter().println(cookie.getName() + "<br>");
            }
        } else {
            response.getWriter().println("Cart is Empty!");
        }

        response.getWriter().println("<br><a href='index.html'>Back to Shopping</a>");
    }
}
