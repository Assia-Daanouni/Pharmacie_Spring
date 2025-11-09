package pharmacie.example.controller.web;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pharmacie.example.dao.*;

@Controller
@RequiredArgsConstructor
public class DashboardController {
    
    private final ProduitRepository produitRepository;
    private final CategorieRepository categorieRepository;
    private final FournisseurRepository fournisseurRepository;
    private final TagRepository tagRepository;
    
    @GetMapping("/")
    public String dashboard(Model model) {
        System.out.println("=== CHARGEMENT DU DASHBOARD ===");
        
        // Statistiques
        model.addAttribute("totalProduits", produitRepository.count());
        model.addAttribute("totalCategories", categorieRepository.count());
        model.addAttribute("totalFournisseurs", fournisseurRepository.count());
        model.addAttribute("totalTags", tagRepository.count());
        
        // Seulement les 5 derniers produits pour le dashboard
        var produitsRecents = produitRepository.findTop5ByOrderByIdDesc();
        System.out.println("📦 Produits récents chargés: " + produitsRecents.size());
        
        model.addAttribute("produits", produitsRecents);
        
        return "dashboard";
    }
}