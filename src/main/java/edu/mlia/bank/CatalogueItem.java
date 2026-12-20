package edu.mlia.bank;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="benchmark_items")
public class CatalogueItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    Long id;
    @Column(nullable=false) String name;
    @Column(length=6200) String description;
    @Column(nullable=false,precision=12,scale=2) BigDecimal price;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) Category category;
    protected CatalogueItem(){}
    CatalogueItem(String name,String description,BigDecimal price,Category category) {
        this.name=name;this.description=description;this.price=price;this.category=category;
    }
    public Long getId(){return id;}
    public String getName(){return name;}
    public String getDescription(){return description;}
    public BigDecimal getPrice(){return price;}
    public Category getCategory(){return category;}
}
