package com.example.inventory.dto;
import java.math.BigDecimal;
import java.time.LocalDate;

public class ProductFilter {
  public String nameLike;
  public Long categoryId;
  public BigDecimal priceMin;
  public BigDecimal priceMax;
  public Boolean active;
  public LocalDate createdFrom;
  public LocalDate createdTo;
  public String orderBy = "name";
  public boolean desc = false;
  public int page = 0;
  public int size = 10;
}
