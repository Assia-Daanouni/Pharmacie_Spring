package pharmacie.example.controller.web;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pharmacie.example.dao.*;
import pharmacie.example.model.Produit;

@Controller
@RequestMapping("/produits") 
@RequiredArgsConstructor
public class ProduitWebController {
    
    private final ProduitRepository produitRepository;
    private final CategorieRepository categorieRepository;
    private final FournisseurRepository fournisseurRepository;
    private final TagRepository tagRepository;
    
    @GetMapping
    public String listProduits(Model model) {
        System.out.println("=== CHARGEMENT DES PRODUITS ===");
     
            var produits = produitRepository.findAll();
            System.out.println("Produits trouvés: " + produits.size());
            
            // Affichez les produits dans les logs pour debug
            produits.forEach(p -> System.out.println(" - " + p.getNom() + " (ID: " + p.getId() + ")"));
            
            model.addAttribute("produits", produits);
            return "produits/list"; // ⬅️ Retour au vrai template

    }
    
    @GetMapping("/{id}")
    public String viewProduit(@PathVariable Long id, Model model) {
        return produitRepository.findById(id)
                .map(produit -> {
                    model.addAttribute("produit", produit);
                    return "produits/view";
                })
                .orElse("redirect:/produits");
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("categories", categorieRepository.findAll());
        model.addAttribute("fournisseurs", fournisseurRepository.findAll());
        model.addAttribute("tags", tagRepository.findAll());
        return "produits/form";
    }
    
    @PostMapping
    public String saveProduit(@ModelAttribute Produit produit) {
        produitRepository.save(produit);
        return "redirect:/produits";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        return produitRepository.findById(id)
                .map(produit -> {
                    model.addAttribute("produit", produit);
                    model.addAttribute("categories", categorieRepository.findAll());
                    model.addAttribute("fournisseurs", fournisseurRepository.findAll());
                    model.addAttribute("tags", tagRepository.findAll());
                    return "produits/form";
                })
                .orElse("redirect:/produits");
    }
    
    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable Long id) {
        produitRepository.deleteById(id);
        return "redirect:/produits";
    }
}