
package com.example.laboratoire_medicale.services;

import com.example.laboratoire_medicale.dao.StockDao;
import com.example.laboratoire_medicale.entities.Stock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StockServiceImpl implements StockService {

    @Autowired
    private StockDao stockDao;

    @Override
    public int save(Stock stock) {
        if (stock == null) {
            return -1;
        } else {
            stockDao.save(stock);
            return 1;
        }
    }

    @Override
    public int update(Long id, Stock stock) {
        if (stock == null || id == null) {
            return -1;
        } else if (stockDao.existsById(id)) {
            Stock loaded = stockDao.findById(id).get();

            loaded.setProduit(stock.getProduit());
            loaded.setMagasin(stock.getMagasin());
            loaded.setQuantity(stock.getQuantity());

            stockDao.save(loaded);
            return 1;
        } else {
            return -1;
        }
    }

    @Override
    public Optional<Stock> findById(Long id) {
        if (id == null) {
            return Optional.empty();
        } else {
            return stockDao.findById(id);
        }
    }

    @Override
    public List<Stock> findAll() {
        return stockDao.findAll();
    }

    @Override
    public List<Stock> findByMagasin(String magasin) {
        if (magasin == null) {
            return List.of();
        } else {
            return stockDao.findByMagasin(magasin);
        }
    }

    @Override
    public List<Stock> findByProduit(String produit) {
        if (produit == null) {
            return List.of();
        } else {
            return stockDao.findByProduit(produit);
        }
    }

    @Override
    public List<Stock> findByMagasinAndProduit(String magasin, String produit) {
        if (magasin == null || produit == null) {
            return List.of();
        } else {
            return stockDao.findByMagasinAndProduit(magasin, produit);
        }
    }

    @Override
    public int deleteById(Long id) {
        if (id == null) {
            return -1;
        } else if (stockDao.existsById(id)) {
            stockDao.deleteById(id);
            return 1;
        } else {
            return -1;
        }
    }
}
