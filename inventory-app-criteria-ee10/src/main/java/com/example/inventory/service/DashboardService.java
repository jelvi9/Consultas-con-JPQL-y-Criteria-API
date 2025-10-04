package com.example.inventory.service;

import com.example.inventory.model.Product;
import com.example.inventory.model.Category;
import com.example.inventory.model.StockMovement;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.*;
import jakarta.persistence.criteria.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@ApplicationScoped
public class DashboardService {
  @PersistenceContext EntityManager em;
  @Inject ConfigService config;

  public record KPIs(long totalProducts, long lowStock, long inactiveProducts,
                     long totalCategories, long movementsThisWeek,
                     LocalDateTime lastInventoryUpdate) {}

  public KPIs compute(){
    CriteriaBuilder cb = em.getCriteriaBuilder();


    var cqCountProd = cb.createQuery(Long.class);
    var rp = cqCountProd.from(Product.class);
    cqCountProd.select(cb.count(rp));
    long totalProducts = em.createQuery(cqCountProd).getSingleResult();

    int thr = config.getLowStockThreshold();


    var cqLow = cb.createQuery(Long.class);
    var pl = cqLow.from(Product.class);
    cqLow.select(cb.count(pl)).where(cb.lt(pl.get("stockActual"), thr));
    long lowStock = em.createQuery(cqLow).getSingleResult();


    var cqIn = cb.createQuery(Long.class);
    var pi = cqIn.from(Product.class);
    cqIn.select(cb.count(pi)).where(cb.isFalse(pi.get("active")));
    long inactive = em.createQuery(cqIn).getSingleResult();


    var cqCat = cb.createQuery(Long.class);
    var rc = cqCat.from(Category.class);
    cqCat.select(cb.count(rc));
    long totalCategories = em.createQuery(cqCat).getSingleResult();


    LocalDate today = LocalDate.now();
    LocalDate start = today.minusDays((today.getDayOfWeek().getValue()%7));
    LocalDate end = start.plusDays(6);
    var cqMov = cb.createQuery(Long.class);
    var rm = cqMov.from(StockMovement.class);
    cqMov.select(cb.count(rm)).where(cb.between(rm.get("date"), start, end));
    long movWeek = em.createQuery(cqMov).getSingleResult();


    var cqMaxMov = cb.createQuery(LocalDateTime.class);
    var rm2 = cqMaxMov.from(StockMovement.class);
    cqMaxMov.select(cb.greatest(rm2.get("createdAt")));
    LocalDateTime maxMov = em.createQuery(cqMaxMov).getResultStream().findFirst().orElse(null);

    var cqMaxProd = cb.createQuery(LocalDateTime.class);
    var rp2 = cqMaxProd.from(Product.class);
    cqMaxProd.select(cb.greatest(rp2.get("updatedAt")));
    LocalDateTime maxProd = em.createQuery(cqMaxProd).getResultStream().findFirst().orElse(null);

    LocalDateTime last = maxMov==null ? maxProd : (maxProd==null ? maxMov : (maxMov.isAfter(maxProd)? maxMov : maxProd));
    return new KPIs(totalProducts, lowStock, inactive, totalCategories, movWeek, last);
  }
}
