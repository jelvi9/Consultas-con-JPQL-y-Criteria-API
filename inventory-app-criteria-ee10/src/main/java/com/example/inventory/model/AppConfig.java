package com.example.inventory.model;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(name="uk_key", columnNames="keyName"))
public class AppConfig {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name="keyName", nullable=false, length=80)
  private String key;

  @Column(nullable=false, length=200)
  private String value;

  public Long getId(){return id;}
  public String getKey(){return key;}
  public void setKey(String key){this.key=key;}
  public String getValue(){return value;}
  public void setValue(String value){this.value=value;}
}
