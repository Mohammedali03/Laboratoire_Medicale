
package com.example.laboratoire_medicale.web;

import com.example.laboratoire_medicale.entities.Stock;
import com.example.laboratoire_medicale.services.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/stocks")
public class StockRestController {

    @Autowired
    private StockService stockService;

    @GetMapping
    public List<Stock> getAll() {
        return stockService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Stock> getById(@PathVariable Long id) {
        return stockService.findById(id);
    }

    @GetMapping("/magasin/{magasin}")
    public List<Stock> getByMagasin(@PathVariable String magasin) {
        return stockService.findByMagasin(magasin);
    }

    @GetMapping("/produit/{produit}")
    public List<Stock> getByProduit(@PathVariable String produit) {
        return stockService.findByProduit(produit);
    }

    @GetMapping("/search")
    public List<Stock> getByMagasinAndProduit(
            @RequestParam String magasin,
            @RequestParam String produit) {
        return stockService.findByMagasinAndProduit(magasin, produit);
    }

    @PostMapping
    public int create(@RequestBody Stock stock) {
       return stockService.save(stock);
    }

    @PutMapping("/{id}")
    public int update(@PathVariable Long id, @RequestBody Stock stock) {
       return stockService.update(id, stock);

    }

    @DeleteMapping("/{id}")
    public int delete(@PathVariable Long id) {
       return stockService.deleteById(id);


    }
}
