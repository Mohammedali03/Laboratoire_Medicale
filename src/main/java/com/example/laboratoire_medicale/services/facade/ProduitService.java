package com.example.laboratoire_medicale.services.facade;

import com.example.laboratoire_medicale.entities.Produit;

import java.util.List;

public interface ProduitService {


    int save(Produit produit);

    int update(String code, Produit produit);

    Produit findById(Long id);

    List<Produit> findAll();

    Produit findByCode(String code);

    List<Produit> findByLibelle(String libelle);

    int deleteByCode(String code);
}
