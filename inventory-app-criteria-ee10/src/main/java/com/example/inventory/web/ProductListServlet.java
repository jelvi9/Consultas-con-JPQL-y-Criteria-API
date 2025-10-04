package com.example.inventory.web;

import com.example.inventory.dto.ProductFilter;
import com.example.inventory.repository.ProductRepository;
import com.example.inventory.model.Category;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;

@WebServlet("/products")
public class ProductListServlet extends HttpServlet {
  @Inject ProductRepository repo;
  @PersistenceContext EntityManager em;

  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    ProductFilter f = new ProductFilter();
    f.nameLike = req.getParameter("q");
    var cat = req.getParameter("categoryId");
    if (cat!=null && !cat.isBlank()) f.categoryId = Long.parseLong(cat);
    var pmin = req.getParameter("pmin"); if (pmin!=null && !pmin.isBlank()) f.priceMin = new BigDecimal(pmin);
    var pmax = req.getParameter("pmax"); if (pmax!=null && !pmax.isBlank()) f.priceMax = new BigDecimal(pmax);
    var act = req.getParameter("active");
    if (act!=null && !act.isBlank()) f.active = "1".equals(act) ? Boolean.TRUE : ("0".equals(act) ? Boolean.FALSE : null);
    var d1 = req.getParameter("from"); if (d1!=null && !d1.isBlank()) f.createdFrom = LocalDate.parse(d1);
    var d2 = req.getParameter("to");   if (d2!=null && !d2.isBlank()) f.createdTo   = LocalDate.parse(d2);
    var order = req.getParameter("order"); if (order!=null) f.orderBy = order;
    var dir = req.getParameter("dir"); if ("desc".equalsIgnoreCase(dir)) f.desc = true;


    req.setAttribute("items", repo.search(f));
    req.setAttribute("total", repo.count(f));
    req.setAttribute("page", f.page);
    req.setAttribute("size", f.size);
    req.setAttribute("order", f.orderBy);
    req.setAttribute("dir", f.desc?"desc":"asc");
    req.setAttribute("categories", em.createQuery("SELECT c FROM Category c WHERE c.active=true ORDER BY c.name", Category.class).getResultList());
    req.getRequestDispatcher("/WEB-INF/jsp/products-list.jsp").forward(req, resp);
  }
}
