package com.example.inventory.dto;
import com.example.inventory.model.MovementType;
import java.time.LocalDate;

public class MovementFilter {
  public Long productId;
  public MovementType type;
  public LocalDate from;
  public LocalDate to;
  public int page=0, size=10;
}
