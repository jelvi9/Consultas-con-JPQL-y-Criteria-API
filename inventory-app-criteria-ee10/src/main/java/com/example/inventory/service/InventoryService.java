package com.example.inventory.service;

import com.example.inventory.model.*;
import com.example.inventory.repository.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class InventoryService {
  @Inject ProductRepository products;
  @Inject StockMovementRepository movements;

  @Transactional
  public void saveProduct(Product p){
    if (p.getPrice().signum()<0) throw new IllegalArgumentException("Precio no puede ser negativo.");
    if (p.getStockActual()<0) throw new IllegalArgumentException("Stock no puede ser negativo.");
    products.save(p);
  }

  @Transactional
  public void deleteProduct(Long id){
    Product p = products.find(id);
    if (p!=null) products.delete(p);
  }

  @Transactional
  public void registerMovement(StockMovement sm, boolean blockOutIfInactive){
    Product p = products.find(sm.getProduct().getId());
    if (p==null) throw new IllegalArgumentException("Producto no encontrado.");

    if (sm.getType()==MovementType.OUT){
      if (blockOutIfInactive && !p.isActive())
        throw new IllegalStateException("El producto está inactivo: no se permiten salidas.");
      int newStock = p.getStockActual() - sm.getQuantity();
      if (newStock < 0) throw new IllegalStateException("La salida dejaría stock negativo.");
      p.setStockActual(newStock);
    } else {
      p.setStockActual(p.getStockActual() + sm.getQuantity());
    }

    products.save(p);
    movements.save(sm);
  }
}
