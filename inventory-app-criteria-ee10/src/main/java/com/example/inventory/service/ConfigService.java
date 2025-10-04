package com.example.inventory.service;

import com.example.inventory.model.AppConfig;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.Optional;

@ApplicationScoped
public class ConfigService {
  @PersistenceContext EntityManager em;

  public int getLowStockThreshold(){
    return find("LOW_STOCK_THRESHOLD").map(Integer::parseInt).orElse(5);
  }

  public void setLowStockThreshold(int value){
    AppConfig cfg = em.createQuery("SELECT c FROM AppConfig c WHERE c.key=:k", AppConfig.class)
                      .setParameter("k","LOW_STOCK_THRESHOLD")
                      .getResultStream().findFirst().orElseGet(AppConfig::new);
    cfg.setKey("LOW_STOCK_THRESHOLD");
    cfg.setValue(Integer.toString(value));
    if (cfg.getId()==null) em.persist(cfg); else em.merge(cfg);
  }

  private Optional<String> find(String key){
    return em.createQuery("SELECT c.value FROM AppConfig c WHERE c.key=:k", String.class)
             .setParameter("k", key).getResultStream().findFirst();
  }
}
