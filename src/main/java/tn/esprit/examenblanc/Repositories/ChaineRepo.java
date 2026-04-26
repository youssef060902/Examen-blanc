package tn.esprit.examenblanc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.examenblanc.Entities.Chaine;

import java.util.List;

@Repository
public interface ChaineRepo extends JpaRepository<Chaine, Long> {

    // Ordonne les chaînes par le nombre de fois où leurs programmes
    // sont marqués comme favoris (affectés à des utilisateurs)
    @Query("SELECT p.chaine FROM Programme p " +
           "JOIN p.utilisateurs u " +
           "GROUP BY p.chaine " +
           "ORDER BY COUNT(u) DESC")
    List<Chaine> findChainesOrderedByFavorisCount();
}
