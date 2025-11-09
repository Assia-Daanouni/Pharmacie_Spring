package pharmacie.example.controller.web;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pharmacie.example.dao.CategorieRepository;
import pharmacie.example.model.Categorie;

@Controller
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategorieWebController {
    
    private final CategorieRepository categorieRepository;
    
    @GetMapping
    public String listCategories(Model model) {
        System.out.println("=== CHARGEMENT DES CATÉGORIES ===");
        var categories = categorieRepository.findAll();
        System.out.println("Catégories trouvées: " + categories.size());
        categories.forEach(c -> System.out.println(" - " + c.getNom() + " (ID: " + c.getId() + ")"));
        
        model.addAttribute("categories", categories);
        return "categories/list";
    }
    
    @GetMapping("/{id}")
    public String viewCategorie(@PathVariable Long id, Model model) {
        return categorieRepository.findById(id)
                .map(categorie -> {
                    model.addAttribute("categorie", categorie);
                    return "categories/view";
                })
                .orElse("redirect:/categories");
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("categorie", new Categorie());
        return "categories/form";
    }
    
    @PostMapping
    public String saveCategorie(@ModelAttribute Categorie categorie) {
        categorieRepository.save(categorie);
        return "redirect:/categories";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        return categorieRepository.findById(id)
                .map(categorie -> {
                    model.addAttribute("categorie", categorie);
                    return "categories/form";
                })
                .orElse("redirect:/categories");
    }
    
    @GetMapping("/delete/{id}")
    public String deleteCategorie(@PathVariable Long id) {
        categorieRepository.deleteById(id);
        return "redirect:/categories";
    }
}