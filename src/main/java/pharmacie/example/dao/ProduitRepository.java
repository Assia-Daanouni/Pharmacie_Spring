package pharmacie.example.dao;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pharmacie.example.model.Produit;
public interface ProduitRepository extends JpaRepository<Produit, Long> {
	List<Produit> findTop5ByOrderByIdDesc();
}
