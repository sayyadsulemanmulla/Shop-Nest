package com.shopnest.servlet;
import javax.servlet.*; import javax.servlet.http.*; import java.io.IOException;
public class ProductServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.getRequestDispatcher("/product.jsp").forward(req, resp);
  }
}
