package com.example.laboratoire_medicale.dao;

import com.example.laboratoire_medicale.entities.Produit;
import com.example.laboratoire_medicale.entities.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProduitDao extends JpaRepository<Produit , Long > {

    Produit findByCode(String code);

    List<Produit> findByLibelle(String libelle);

    List<Produit> findByDescription(String description);

    Produit deleteByCode(String code);


}
