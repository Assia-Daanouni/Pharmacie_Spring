package pharmacie.example.controller;


import pharmacie.example.model.Categorie;
import pharmacie.example.dao.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategorieRestController {
    
    @Autowired
    private CategorieRepository categorieRepository;
    
    @GetMapping
    public List<Categorie> getAllCategories() {
        return categorieRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Categorie> getCategorieById(@PathVariable Long id) {
        Optional<Categorie> categorie = categorieRepository.findById(id);
        return categorie.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Categorie> createCategorie(@RequestBody Categorie categorie) {
        try {
            Categorie savedCategorie = categorieRepository.save(categorie);
            return new ResponseEntity<>(savedCategorie, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Categorie> updateCategorie(@PathVariable Long id, @RequestBody Categorie categorieDetails) {
        Optional<Categorie> categorieData = categorieRepository.findById(id);
        
        if (categorieData.isPresent()) {
            Categorie categorie = categorieData.get();
            categorie.setNom(categorieDetails.getNom());
            categorie.setDescription(categorieDetails.getDescription());
            return new ResponseEntity<>(categorieRepository.save(categorie), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteCategorie(@PathVariable Long id) {
        try {
            categorieRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}