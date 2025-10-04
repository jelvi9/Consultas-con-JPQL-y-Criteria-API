package com.example.inventory.repository;

import com.example.inventory.dto.ProductFilter;
import com.example.inventory.dto.ProductListDTO;
import com.example.inventory.model.Product;
import com.example.inventory.model.Category;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import jakarta.persistence.criteria.*;
import java.util.*;

@ApplicationScoped
public class ProductRepository {

  @PersistenceContext EntityManager em;

  public List<ProductListDTO> search(ProductFilter f) {
    CriteriaBuilder cb = em.getCriteriaBuilder();
    CriteriaQuery<ProductListDTO> cq = cb.createQuery(ProductListDTO.class);
    Root<Product> p = cq.from(Product.class);
    Join<Product, Category> c = p.join("category");

    List<Predicate> preds = new ArrayList<>();

    if (f.nameLike != null && !f.nameLike.isBlank())
      preds.add(cb.like(cb.lower(p.get("name")), "%"+f.nameLike.toLowerCase()+"%"));

    if (f.categoryId != null)
      preds.add(cb.equal(c.get("id"), f.categoryId));

    if (f.priceMin != null)
      preds.add(cb.ge(p.get("price"), f.priceMin));

    if (f.priceMax != null)
      preds.add(cb.le(p.get("price"), f.priceMax));

    if (f.active != null)
      preds.add(cb.equal(p.get("active"), f.active));

    if (f.createdFrom != null)
      preds.add(cb.greaterThanOrEqualTo(p.get("createdAt"), f.createdFrom.atStartOfDay()));

    if (f.createdTo != null)
      preds.add(cb.lessThan(p.get("createdAt"), f.createdTo.plusDays(1).atStartOfDay()));

    cq.select(cb.construct(ProductListDTO.class,
            p.get("id"),
            p.get("name"),
            c.get("name"),
            p.get("price"),
            p.get("stockActual"),
            p.get("active")
        ))
      .where(preds.toArray(new Predicate[0]));

    Path<?> orderPath = switch (f.orderBy) {
      case "price" -> p.get("price");
      case "createdAt" -> p.get("createdAt");
      case "stockActual" -> p.get("stockActual");
      default -> p.get("name");
    };
    cq.orderBy(f.desc ? cb.desc(orderPath) : cb.asc(orderPath));

    TypedQuery<ProductListDTO> q = em.createQuery(cq);
    q.setFirstResult(f.page * f.size);
    q.setMaxResults(f.size);
    return q.getResultList();
  }

  public long count(ProductFilter f) {
    CriteriaBuilder cb = em.getCriteriaBuilder();
    CriteriaQuery<Long> cq = cb.createQuery(Long.class);
    Root<Product> p = cq.from(Product.class);
    Join<Product, Category> c = p.join("category");

    List<Predicate> preds = new ArrayList<>();
    if (f.nameLike != null && !f.nameLike.isBlank())
      preds.add(cb.like(cb.lower(p.get("name")), "%"+f.nameLike.toLowerCase()+"%"));
    if (f.categoryId != null) preds.add(cb.equal(c.get("id"), f.categoryId));
    if (f.priceMin != null) preds.add(cb.ge(p.get("price"), f.priceMin));
    if (f.priceMax != null) preds.add(cb.le(p.get("price"), f.priceMax));
    if (f.active != null) preds.add(cb.equal(p.get("active"), f.active));
    if (f.createdFrom != null) preds.add(cb.greaterThanOrEqualTo(p.get("createdAt"), f.createdFrom.atStartOfDay()));
    if (f.createdTo != null) preds.add(cb.lessThan(p.get("createdAt"), f.createdTo.plusDays(1).atStartOfDay()));

    cq.select(cb.count(p)).where(preds.toArray(new Predicate[0]));
    return em.createQuery(cq).getSingleResult();
  }

  public Product find(Long id){ return em.find(Product.class, id); }
  public void save(Product p){ if(p.getId()==null) em.persist(p); else em.merge(p); }
  public void delete(Product p){ em.remove(em.contains(p)?p:em.merge(p)); }
}
