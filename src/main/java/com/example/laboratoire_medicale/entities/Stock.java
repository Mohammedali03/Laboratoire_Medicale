package com.example.laboratoire_medicale.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Stock {

    @Id
    @GeneratedValue
    private Long id;
    @ManyToOne
    private Produit produit;
    private String ref;
    private String magasin;
    private BigDecimal quantity;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public String getMagasin() {
        return magasin;
    }

    public void setMagasin(String magasin) {
        this.magasin = magasin;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }
}
