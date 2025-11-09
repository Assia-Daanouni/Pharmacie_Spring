package pharmacie.example.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import pharmacie.example.model.Categorie;
public interface CategorieRepository extends JpaRepository<Categorie, Long> {

}
