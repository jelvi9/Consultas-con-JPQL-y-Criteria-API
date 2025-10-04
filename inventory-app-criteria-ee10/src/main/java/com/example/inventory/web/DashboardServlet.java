package com.example.inventory.web;

import com.example.inventory.service.DashboardService;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("")
public class DashboardServlet extends HttpServlet {
  @Inject DashboardService dashboard;

  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    var kpis = dashboard.compute();
    req.setAttribute("kpis", kpis);
    req.getRequestDispatcher("/WEB-INF/jsp/dashboard.jsp").forward(req, resp);
  }
}
