package com.example.inventory.dto;
import java.math.BigDecimal;
public record ProductListDTO(Long id, String name, String categoryName,
                             BigDecimal price, Integer stockActual, boolean active) {}
