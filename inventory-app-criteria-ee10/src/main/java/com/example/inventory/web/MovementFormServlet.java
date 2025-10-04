package com.example.inventory.web;

import com.example.inventory.model.*;
import com.example.inventory.service.InventoryService;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/movements/form")
public class MovementFormServlet extends HttpServlet {
  @Inject InventoryService service;
  @PersistenceContext EntityManager em;

  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setAttribute("products", em.createQuery("SELECT p FROM Product p WHERE p.active=true ORDER BY p.name", Product.class).getResultList());
    req.getRequestDispatcher("/WEB-INF/jsp/movement-form.jsp").forward(req, resp);
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    Long productId = Long.parseLong(req.getParameter("productId"));
    MovementType type = MovementType.valueOf(req.getParameter("type"));
    int quantity = Integer.parseInt(req.getParameter("quantity"));
    LocalDate date = LocalDate.parse(req.getParameter("date"));
    String reason = req.getParameter("reason");

    Product p = em.find(Product.class, productId);
    StockMovement sm = new StockMovement();
    sm.setProduct(p);
    sm.setType(type);
    sm.setQuantity(quantity);
    sm.setDate(date);
    sm.setReason(reason);

    try {
      service.registerMovement(sm, true);
      resp.sendRedirect(req.getContextPath()+"/movements?ok=1");
    } catch (Exception ex){
      req.setAttribute("error", ex.getMessage());
      req.setAttribute("products", em.createQuery("SELECT p FROM Product p WHERE p.active=true ORDER BY p.name", Product.class).getResultList());
      req.getRequestDispatcher("/WEB-INF/jsp/movement-form.jsp").forward(req, resp);
    }
  }
}
