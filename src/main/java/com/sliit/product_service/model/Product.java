package com.sliit.product_service.model;

import jakarta.persistence.*;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;
    public String name;
    public Double price;

    public Product(){}

    public Product(String name,Double price){
        this.name=name;
        this.price=price;
    }

   public Long getId(){return id;}
   public void setId(Long id ){this.id=id;}

    public String getName(){return name;}
    public void setName(String name){this.name=name;}

    public Double getPrice(){return price;}
    public void setPrice(Double price){this.price=price;}




}
