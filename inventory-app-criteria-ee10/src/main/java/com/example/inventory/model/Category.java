package com.example.inventory.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
public class Category {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank
  @Column(nullable=false, length=120)
  private String name;

  @Column(nullable=false)
  private boolean active = true;

  @Column(nullable=false) private LocalDateTime createdAt = LocalDateTime.now();
  @Column(nullable=false) private LocalDateTime updatedAt = LocalDateTime.now();

  @PreUpdate void preUpdate(){ updatedAt = LocalDateTime.now(); }

  public Long getId(){return id;}
  public void setId(Long id){this.id=id;}
  public String getName(){return name;}
  public void setName(String name){this.name=name;}
  public boolean isActive(){return active;}
  public void setActive(boolean active){this.active=active;}
  public LocalDateTime getCreatedAt(){return createdAt;}
  public LocalDateTime getUpdatedAt(){return updatedAt;}
}
