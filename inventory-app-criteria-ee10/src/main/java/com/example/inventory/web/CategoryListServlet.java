package com.example.inventory.web;

import com.example.inventory.model.Category;
import jakarta.persistence.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/categories")
public class CategoryListServlet extends HttpServlet {
  @PersistenceContext EntityManager em;

  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    List<Category> categories = em.createQuery("SELECT c FROM Category c ORDER BY c.name", Category.class).getResultList();
    req.setAttribute("items", categories);
    req.getRequestDispatcher("/WEB-INF/jsp/categories-list.jsp").forward(req, resp);
  }
}
