package com.shopora.catalog.product;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity @Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false) private String name;
 @NotBlank @Column(nullable=false, unique=true) private String sku;
 @NotBlank @Column(nullable=false) private String description;
 @NotBlank @Column(nullable=false) private String category;
 @NotNull @DecimalMin("0.00") @Column(nullable=false, precision=12, scale=2) private BigDecimal price;
 @Min(0) @Column(nullable=false) private int stockQuantity;
 @Column(nullable=false) private boolean active=true;
 public Product() {}
 public Product(String name,String sku,String description,String category,BigDecimal price,int stockQuantity){this.name=name;this.sku=sku;this.description=description;this.category=category;this.price=price;this.stockQuantity=stockQuantity;}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;} public String getSku(){return sku;} public void setSku(String v){sku=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public String getCategory(){return category;} public void setCategory(String v){category=v;} public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;} public int getStockQuantity(){return stockQuantity;} public void setStockQuantity(int v){stockQuantity=v;} public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
