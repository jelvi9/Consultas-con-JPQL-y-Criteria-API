package com.example.inventory.web;

import com.example.inventory.service.ConfigService;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/config")
public class ConfigServlet extends HttpServlet {
  @Inject ConfigService cfg;

  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setAttribute("threshold", cfg.getLowStockThreshold());
    req.getRequestDispatcher("/WEB-INF/jsp/config.jsp").forward(req, resp);
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    int t = Integer.parseInt(req.getParameter("threshold"));
    cfg.setLowStockThreshold(t);
    resp.sendRedirect(req.getContextPath()+"/config?ok=1");
  }
}
