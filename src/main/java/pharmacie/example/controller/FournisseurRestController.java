package pharmacie.example.controller;

import pharmacie.example.model.Fournisseur;
import pharmacie.example.dao.FournisseurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/fournisseurs")
@CrossOrigin(origins = "*")
public class FournisseurRestController {
	 
    @Autowired
    private FournisseurRepository fournisseurRepository;
    
    @GetMapping
    public List<Fournisseur> getAllFournisseurs() {
        return fournisseurRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Fournisseur> getFournisseurById(@PathVariable Long id) {
        Optional<Fournisseur> fournisseur = fournisseurRepository.findById(id);
        return fournisseur.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Fournisseur> createFournisseur(@RequestBody Fournisseur fournisseur) {
        try {
            Fournisseur savedFournisseur = fournisseurRepository.save(fournisseur);
            return new ResponseEntity<>(savedFournisseur, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Fournisseur> updateFournisseur(@PathVariable Long id, @RequestBody Fournisseur fournisseurDetails) {
        Optional<Fournisseur> fournisseurData = fournisseurRepository.findById(id);
        
        if (fournisseurData.isPresent()) {
            Fournisseur fournisseur = fournisseurData.get();
            fournisseur.setNom(fournisseurDetails.getNom());
            fournisseur.setContact(fournisseurDetails.getContact());
            fournisseur.setAdresse(fournisseurDetails.getAdresse());
            return new ResponseEntity<>(fournisseurRepository.save(fournisseur), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteFournisseur(@PathVariable Long id) {
        try {
            fournisseurRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
