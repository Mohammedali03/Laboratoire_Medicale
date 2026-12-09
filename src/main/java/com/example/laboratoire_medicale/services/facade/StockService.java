
package com.example.laboratoire_medicale.services.facade;

import com.example.laboratoire_medicale.entities.Stock;
import java.util.List;

public interface StockService {

    int save(Stock stock);

    int update(Long id, Stock stock);

    Stock findById(Long id);

    List<Stock> findAll();

    List<Stock> findByMagasin(String magasin);

    List<Stock> findByProduit(String produit);

    List<Stock> findByMagasinAndProduit(String magasin, String produit);

    int deleteById(Long id);
}
