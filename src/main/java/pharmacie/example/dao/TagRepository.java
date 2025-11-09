package pharmacie.example.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import pharmacie.example.model.Tag;
public interface TagRepository extends JpaRepository<Tag, Long> {

}
