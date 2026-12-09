package com.example.laboratoire_medicale.ws.facade;

import com.example.laboratoire_medicale.entities.Produit;
import com.example.laboratoire_medicale.entities.Stock;
import com.example.laboratoire_medicale.services.facade.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produit/")
public class ProduitController {

    @Autowired
    private  ProduitService produitService;
    @GetMapping
    public List<Produit> getAll() {
        return produitService.findAll();
    }

    @GetMapping("/{id}")
    public Produit getById(@PathVariable Long id) {
        return produitService.findById(id);
    }

    @GetMapping("/code/{code}")
    public Produit getByCode(@PathVariable String code) {
        return produitService.findByCode(code);
    }

    @GetMapping("/libelle/{libelle}")
    public List<Produit> getByLibelle(@PathVariable String libelle) {
        return produitService.findByLibelle(libelle);
    }



    @PostMapping
    public int create(@RequestBody Produit produit) {
        return produitService.save(produit);
    }

    @PutMapping("/{code}")
    public int update(@PathVariable String code, @RequestBody Produit produit) {
        return produitService.update(code , produit);

    }

    @DeleteMapping("/{code}")
    public int delete(@PathVariable String code) {
        return produitService.deleteByCode(code);


    }
}
