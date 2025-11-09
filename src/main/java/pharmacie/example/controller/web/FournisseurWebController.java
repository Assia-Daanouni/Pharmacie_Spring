package pharmacie.example.controller.web;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pharmacie.example.dao.FournisseurRepository;
import pharmacie.example.model.Fournisseur;

@Controller
@RequestMapping("/fournisseurs")
@RequiredArgsConstructor
public class FournisseurWebController {
    
    private final FournisseurRepository fournisseurRepository;
    
    @GetMapping
    public String listFournisseurs(Model model) {
        System.out.println("=== CHARGEMENT DES FOURNISSEURS ===");
        var fournisseurs = fournisseurRepository.findAll();
        System.out.println("Fournisseurs trouvés: " + fournisseurs.size());
        fournisseurs.forEach(f -> System.out.println(" - " + f.getNom() + " (ID: " + f.getId() + ")"));
        
        model.addAttribute("fournisseurs", fournisseurs);
        return "fournisseurs/list";
    }
    
    @GetMapping("/{id}")
    public String viewFournisseur(@PathVariable Long id, Model model) {
        return fournisseurRepository.findById(id)
                .map(fournisseur -> {
                    model.addAttribute("fournisseur", fournisseur);
                    return "fournisseurs/view";
                })
                .orElse("redirect:/fournisseurs");
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("fournisseur", new Fournisseur());
        return "fournisseurs/form";
    }
    
    @PostMapping
    public String saveFournisseur(@ModelAttribute Fournisseur fournisseur) {
        fournisseurRepository.save(fournisseur);
        return "redirect:/fournisseurs";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        return fournisseurRepository.findById(id)
                .map(fournisseur -> {
                    model.addAttribute("fournisseur", fournisseur);
                    return "fournisseurs/form";
                })
                .orElse("redirect:/fournisseurs");
    }
    
    @GetMapping("/delete/{id}")
    public String deleteFournisseur(@PathVariable Long id) {
        fournisseurRepository.deleteById(id);
        return "redirect:/fournisseurs";
    }
}