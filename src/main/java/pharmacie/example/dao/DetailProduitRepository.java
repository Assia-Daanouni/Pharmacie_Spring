package pharmacie.example.dao;
import org.springframework.data.jpa.repository.JpaRepository;

import pharmacie.example.model.DetailProduit;
public interface DetailProduitRepository extends JpaRepository<DetailProduit, Long> {

}
