package com.example.inventory.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class StockMovement {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional=false) @JoinColumn(name="product_id", nullable=false)
  private Product product;

  @Enumerated(EnumType.STRING) @Column(nullable=false)
  private MovementType type;

  @NotNull @Min(1) @Column(nullable=false)
  private Integer quantity;

  @NotNull @Column(nullable=false)
  private LocalDate date;

  @Column(length=200)
  private String reason;

  @Column(nullable=false)
  private LocalDateTime createdAt = LocalDateTime.now();

  public Long getId(){return id;}
  public void setId(Long id){this.id=id;}
  public Product getProduct(){return product;}
  public void setProduct(Product product){this.product=product;}
  public MovementType getType(){return type;}
  public void setType(MovementType type){this.type=type;}
  public Integer getQuantity(){return quantity;}
  public void setQuantity(Integer quantity){this.quantity=quantity;}
  public LocalDate getDate(){return date;}
  public void setDate(LocalDate date){this.date=date;}
  public String getReason(){return reason;}
  public void setReason(String reason){this.reason=reason;}
  public LocalDateTime getCreatedAt(){return createdAt;}
}
