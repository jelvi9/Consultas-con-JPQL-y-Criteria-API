package com.example.inventory.repository;

import com.example.inventory.dto.MovementFilter;
import com.example.inventory.model.StockMovement;
import com.example.inventory.model.MovementType;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import jakarta.persistence.criteria.*;
import java.util.*;

@ApplicationScoped
public class StockMovementRepository {
  @PersistenceContext EntityManager em;

  public List<StockMovement> search(MovementFilter f){
    CriteriaBuilder cb = em.getCriteriaBuilder();
    CriteriaQuery<StockMovement> cq = cb.createQuery(StockMovement.class);
    Root<StockMovement> m = cq.from(StockMovement.class);
    List<Predicate> preds = new ArrayList<>();

    if (f.productId != null) preds.add(cb.equal(m.get("product").get("id"), f.productId));
    if (f.type != null) preds.add(cb.equal(m.get("type"), f.type));
    if (f.from != null) preds.add(cb.greaterThanOrEqualTo(m.get("date"), f.from));
    if (f.to != null) preds.add(cb.lessThanOrEqualTo(m.get("date"), f.to));

    cq.select(m).where(preds.toArray(new Predicate[0]))
      .orderBy(cb.desc(m.get("date")), cb.desc(m.get("id")));

    TypedQuery<StockMovement> q = em.createQuery(cq);
    q.setFirstResult(f.page * f.size);
    q.setMaxResults(f.size);
    return q.getResultList();
  }

  public long count(MovementFilter f){
    CriteriaBuilder cb = em.getCriteriaBuilder();
    CriteriaQuery<Long> cq = cb.createQuery(Long.class);
    Root<StockMovement> m = cq.from(StockMovement.class);
    List<Predicate> preds = new ArrayList<>();
    if (f.productId != null) preds.add(cb.equal(m.get("product").get("id"), f.productId));
    if (f.type != null) preds.add(cb.equal(m.get("type"), f.type));
    if (f.from != null) preds.add(cb.greaterThanOrEqualTo(m.get("date"), f.from));
    if (f.to != null) preds.add(cb.lessThanOrEqualTo(m.get("date"), f.to));
    cq.select(cb.count(m)).where(preds.toArray(new Predicate[0]));
    return em.createQuery(cq).getSingleResult();
  }

  public void save(StockMovement sm){
    if (sm.getId()==null) em.persist(sm); else em.merge(sm);
  }
}
