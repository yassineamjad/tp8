package edu.mlia.bank;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="benchmark_categories")
public class Category {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    Long id;
    @Column(nullable=false) String name;
    @Column(length=6200) String description;
    @OneToMany(mappedBy="category") List<CatalogueItem> items=new ArrayList<>();
    protected Category() {}
    Category(String name,String description){this.name=name;this.description=description;}
    public Long getId(){return id;}
    public String getName(){return name;}
    public String getDescription(){return description;}
    public List<CatalogueItem> getItems(){return items;}
}
