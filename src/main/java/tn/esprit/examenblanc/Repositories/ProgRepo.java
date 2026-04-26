package tn.esprit.examenblanc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.examenblanc.Entities.Programme;

import java.util.Optional;

@Repository
public interface ProgRepo extends JpaRepository<Programme, Long> {

    Optional<Programme> findByPrNom(String prNom);
}
