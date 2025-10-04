package com.example.inventory.web;

import com.example.inventory.model.Category;
import jakarta.persistence.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/categories/form")
public class CategoryFormServlet extends HttpServlet {
  @PersistenceContext EntityManager em;

  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    String id = req.getParameter("id");
    if (id!=null && !id.isBlank()) {
      req.setAttribute("item", em.find(Category.class, Long.parseLong(id)));
    }
    if ("1".equals(req.getParameter("delete")) && id!=null) {
      Category c = em.find(Category.class, Long.parseLong(id));
      if (c!=null) em.remove(c);
      resp.sendRedirect(req.getContextPath()+"/categories?ok=1");
      return;
    }
    req.getRequestDispatcher("/WEB-INF/jsp/category-form.jsp").forward(req, resp);
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    Long id = req.getParameter("id")==null||req.getParameter("id").isBlank()? null : Long.parseLong(req.getParameter("id"));
    String name = req.getParameter("name");
    boolean active = "on".equals(req.getParameter("active"));

    Category c = id==null? new Category() : em.find(Category.class, id);
    c.setName(name);
    c.setActive(active);

    if (id==null) em.persist(c); else em.merge(c);
    resp.sendRedirect(req.getContextPath()+"/categories?ok=1");
  }
}
