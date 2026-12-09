
package com.example.laboratoire_medicale.services.impl;

import com.example.laboratoire_medicale.dao.StockDao;
import com.example.laboratoire_medicale.entities.Produit;
import com.example.laboratoire_medicale.entities.Stock;
import com.example.laboratoire_medicale.services.facade.ProduitService;
import com.example.laboratoire_medicale.services.facade.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StockServiceImpl implements StockService {

    @Autowired
    private StockDao dao;
    @Autowired
    private ProduitService produitService;

    @Override

    public int save(Stock stock) {
        if (dao.findByRef(stock.getRef()) != null)
            return -1;
        else {
            Produit produit = produitService.findByCode(stock.getProduit().getCode());
            stock.setProduit(produit);
            if (produit == null) return -2;
            else {
                dao.save(stock);
                return 1;
            }
        }

    }
    @Override
    public int update(Long id, Stock stock) {
        if (stock == null || id == null) {
            return -1;
        } else if (dao.existsById(id)) {
            Stock loaded = dao.findById(id).get();

            loaded.setProduit(stock.getProduit());
            loaded.setMagasin(stock.getMagasin());
            loaded.setQuantity(stock.getQuantity());

            dao.save(loaded);
            return 1;
        } else {
            return -1;
        }
    }

    @Override
    public Stock findById(Long id) {
        return dao.findById(id).orElse(null);

    }

    @Override
    public List<Stock> findAll() {
        return dao.findAll();
    }

    @Override
    public List<Stock> findByMagasin(String magasin) {
        if (magasin == null) {
            return List.of();
        } else {
            return dao.findByMagasin(magasin);
        }
    }

    @Override
    public List<Stock> findByProduit(String produit) {
        if (produit == null) {
            return List.of();
        } else {
            return dao.findByProduit(produit);
        }
    }

    @Override
    public List<Stock> findByMagasinAndProduit(String magasin, String produit) {
        if (magasin == null || produit == null) {
            return List.of();
        } else {
            return dao.findByMagasinAndProduit(magasin, produit);
        }
    }

    @Override
    public int deleteById(Long id) {
        if (id == null) {
            return -1;
        } else if (dao.existsById(id)) {
            dao.deleteById(id);
            return 1;
        } else {
            return -1;
        }
    }
}
