package com.shoppingcart.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class AddToCartServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String[] items = request.getParameterValues("item");

        if (items != null) {
            for (String item : items) {
                Cookie cookie = new Cookie(item, item);
                cookie.setMaxAge(60 * 60); // 1 hour
                response.addCookie(cookie);
            }
        }

        response.setContentType("text/html");
        response.getWriter().println("<h2>Items Added to Cart Successfully!</h2>");
        response.getWriter().println("<a href='index.html'>Add More Items</a><br>");
        response.getWriter().println("<a href='viewCart'>View Cart</a>");
    }
}
