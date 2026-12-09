package com.example.laboratoire_medicale.services.impl;

import com.example.laboratoire_medicale.dao.ProduitDao;
import com.example.laboratoire_medicale.entities.Produit;
import com.example.laboratoire_medicale.services.facade.ProduitService;
import com.example.laboratoire_medicale.services.facade.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProduitServiceImpl implements ProduitService {

    @Autowired
    private ProduitDao dao;

    @Override

    public int save(Produit produit) {


        if (produit == null) {
            return -1;
        } else {
            dao.save(produit);
            return 1;
        }
    }

    @Override
    public int update(String code, Produit produit) {

        if (produit == null || code == null) {
            return -1;
        } else if (dao.findByCode(code) != null) {
            Produit loaded = dao.findByCode(code);

            loaded.setCode(produit.getCode());
            loaded.setLibelle(produit.getLibelle());
            loaded.setDescription(produit.getDescription());

            dao.save(loaded);
            return 1;
        }else{
            return -1;
        }
    }

    @Override
    public Produit findById(Long id) {
        return dao.findById(id).orElse(null) ;
    }

    @Override
    public List<Produit> findAll() {
        return dao.findAll();
    }

    @Override
    public Produit findByCode(String code) {

        if (code == null )
            return null;
        Produit loaded = dao.findByCode(code);
        if (loaded == null){
            return null;
        }else return loaded;
    }

    @Override
    public List<Produit> findByLibelle(String libelle) {
        if (libelle == null )
            return List.of();
        List<Produit> loaded = dao.findByLibelle(libelle);
        if (loaded == null){
            return List.of();
        }else return loaded;
    }

    @Override
    public int deleteByCode(String code) {
        if (code == null) return -1;
        else if (dao.findByCode(code) == null)
            return -2;
        else {
            dao.deleteByCode(code);
            return 1;
        }
    }
}
