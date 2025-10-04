package com.example.inventory.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(uniqueConstraints = {
  @UniqueConstraint(name="uk_product_name_category", columnNames = {"name","category_id"})
})
public class Product {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank @Column(nullable=false, length=150)
  private String name;

  @NotNull @DecimalMin("0.00") @Column(nullable=false, precision=12, scale=2)
  private BigDecimal price = BigDecimal.ZERO;

  @NotNull @Min(0) @Column(nullable=false)
  private Integer stockActual = 0;

  @Column(nullable=false) private boolean active = true;

  @ManyToOne(optional=false) @JoinColumn(name="category_id", nullable=false)
  private Category category;

  @Column(nullable=false) private LocalDateTime createdAt = LocalDateTime.now();
  @Column(nullable=false) private LocalDateTime updatedAt = LocalDateTime.now();
  @PreUpdate void preUpdate(){ updatedAt = LocalDateTime.now(); }

  public Long getId(){return id;}
  public void setId(Long id){this.id=id;}
  public String getName(){return name;}
  public void setName(String name){this.name=name;}
  public BigDecimal getPrice(){return price;}
  public void setPrice(BigDecimal price){this.price=price;}
  public Integer getStockActual(){return stockActual;}
  public void setStockActual(Integer stockActual){this.stockActual=stockActual;}
  public boolean isActive(){return active;}
  public void setActive(boolean active){this.active=active;}
  public Category getCategory(){return category;}
  public void setCategory(Category category){this.category=category;}
  public LocalDateTime getCreatedAt(){return createdAt;}
  public LocalDateTime getUpdatedAt(){return updatedAt;}
}
