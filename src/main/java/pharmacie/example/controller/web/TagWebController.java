package pharmacie.example.controller.web;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pharmacie.example.dao.TagRepository;
import pharmacie.example.model.Tag;

@Controller
@RequestMapping("/tags")
@RequiredArgsConstructor
public class TagWebController {
    
    private final TagRepository tagRepository;
    
    @GetMapping
    public String listTags(Model model) {
        System.out.println("=== CHARGEMENT DES TAGS ===");
        
        // Chargez les tags sans les relations pour éviter les boucles
        var tags = tagRepository.findAll();
        
        // Debug
        System.out.println("Tags trouvés: " + tags.size());
        tags.forEach(t -> {
            System.out.println(" - " + t.getLibelle() + " (ID: " + t.getId() + ")");
            // Ne pas appeler t.getProduits() ici pour éviter StackOverflow
        });
        
        model.addAttribute("tags", tags);
        return "tags/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("tag", new Tag());
        model.addAttribute("isEdit", false);
        return "tags/form";
    }
    
    @PostMapping
    public String saveTag(@ModelAttribute Tag tag) {
        tagRepository.save(tag);
        return "redirect:/tags";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        return tagRepository.findById(id)
                .map(tag -> {
                    model.addAttribute("tag", tag);
                    model.addAttribute("isEdit", true);
                    return "tags/form";
                })
                .orElse("redirect:/tags");
    }
    
    @GetMapping("/delete/{id}")
    public String deleteTag(@PathVariable Long id) {
        tagRepository.deleteById(id);
        return "redirect:/tags";
    }
}