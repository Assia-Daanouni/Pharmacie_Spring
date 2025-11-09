package pharmacie.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import pharmacie.example.model.Produit;
import pharmacie.example.dao.ProduitRepository;

@RestController
@RequestMapping("/api/produits")
@CrossOrigin("*") // permet les requêtes depuis le front ou Postman
public class ProduitRestController {

    @Autowired
    private ProduitRepository produitRepository;

    // ✅ GET - Liste de tous les produits
    @GetMapping
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    // ✅ GET - Produit par ID
    @GetMapping("/{id}")
    public Produit getProduitById(@PathVariable Long id) {
        return produitRepository.findById(id).orElse(null);
    }

    // ✅ POST - Ajouter un produit
    @PostMapping
    public Produit addProduit(@RequestBody Produit produit) {
        return produitRepository.save(produit);
    }

    // ✅ PUT - Modifier un produit
    @PutMapping("/{id}")
    public Produit updateProduit(@PathVariable Long id, @RequestBody Produit produit) {
        produit.setId(id);
        return produitRepository.save(produit);
    }

    // ✅ DELETE - Supprimer un produit
    @DeleteMapping("/{id}")
    public void deleteProduit(@PathVariable Long id) {
        produitRepository.deleteById(id);
    }
}
