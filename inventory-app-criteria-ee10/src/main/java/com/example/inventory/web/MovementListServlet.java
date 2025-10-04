package com.example.inventory.web;

import com.example.inventory.dto.MovementFilter;
import com.example.inventory.model.*;
import com.example.inventory.repository.StockMovementRepository;
import jakarta.inject.Inject;
import jakarta.persistence.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/movements")
public class MovementListServlet extends HttpServlet {
  @Inject StockMovementRepository repo;
  @PersistenceContext EntityManager em;

  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    MovementFilter f = new MovementFilter();
    var prod = req.getParameter("productId");
    if (prod!=null && !prod.isBlank()) f.productId = Long.parseLong(prod);
    var t = req.getParameter("type");
    if (t!=null && !t.isBlank()) f.type = MovementType.valueOf(t);
    var d1 = req.getParameter("from"); if (d1!=null && !d1.isBlank()) f.from = LocalDate.parse(d1);
    var d2 = req.getParameter("to");   if (d2!=null && !d2.isBlank()) f.to   = LocalDate.parse(d2);
    var page = req.getParameter("page"); if (page!=null) f.page = Math.max(0, Integer.parseInt(page));
    var size = req.getParameter("size"); if (size!=null) f.size = Math.max(1, Integer.parseInt(size));

    req.setAttribute("items", repo.search(f));
    req.setAttribute("total", repo.count(f));
    req.setAttribute("page", f.page);
    req.setAttribute("size", f.size);
    req.setAttribute("products", em.createQuery("SELECT p FROM Product p ORDER BY p.name", Product.class).getResultList());
    req.getRequestDispatcher("/WEB-INF/jsp/movements-list.jsp").forward(req, resp);
  }
}
