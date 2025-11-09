package pharmacie.example.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import pharmacie.example.model.Fournisseur;
public interface FournisseurRepository extends JpaRepository<Fournisseur, Long>  {

}
