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
import java.math.BigDecimal;

@WebServlet("/products/form")
public class ProductFormServlet extends HttpServlet {
  @Inject InventoryService service;
  @PersistenceContext EntityManager em;

  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String id = req.getParameter("id");
    if (id!=null && !id.isBlank()) {
      Product p = em.find(Product.class, Long.parseLong(id));
      req.setAttribute("item", p);
    }
    req.setAttribute("categories", em.createQuery("SELECT c FROM Category c ORDER BY c.name", Category.class).getResultList());


    if ("1".equals(req.getParameter("delete")) && id!=null) {
      service.deleteProduct(Long.parseLong(id));
      resp.sendRedirect(req.getContextPath()+"/products?ok=1");
      return;
    }
    req.getRequestDispatcher("/WEB-INF/jsp/product-form.jsp").forward(req, resp);
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    Long id = req.getParameter("id")==null||req.getParameter("id").isBlank()? null : Long.parseLong(req.getParameter("id"));
    String name = req.getParameter("name");
    BigDecimal price = new BigDecimal(req.getParameter("price"));
    Integer stock = Integer.parseInt(req.getParameter("stockActual"));
    boolean active = "on".equals(req.getParameter("active"));
    Long categoryId = Long.parseLong(req.getParameter("categoryId"));

    Category c = em.find(Category.class, categoryId);

    Product p = id==null? new Product() : em.find(Product.class, id);
    p.setName(name);
    p.setPrice(price);
    p.setStockActual(stock);
    p.setActive(active);
    p.setCategory(c);

    try {
      service.saveProduct(p);
      resp.sendRedirect(req.getContextPath()+"/products?ok=1");
    } catch (Exception ex){
      req.setAttribute("error", ex.getMessage());
      req.setAttribute("item", p);
      req.setAttribute("categories", em.createQuery("SELECT c FROM Category c ORDER BY c.name", Category.class).getResultList());
      req.getRequestDispatcher("/WEB-INF/jsp/product-form.jsp").forward(req, resp);
    }
  }
}
