package tn.esprit.examenblanc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.examenblanc.Entities.Utilisateur;
import tn.esprit.examenblanc.Enums.Profession;
import tn.esprit.examenblanc.Enums.Thematique;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<Utilisateur, Long> {

    Optional<Utilisateur> findByUsrNom(String usrNom);

    @Query("SELECT DISTINCT u FROM Utilisateur u " +
           "JOIN u.programmes p " +
           "JOIN p.chaine c " +
           "WHERE u.profession = :p " +
           "AND u.usrDateInscription > :d " +
           "AND c.chTheme = :t")
    List<Utilisateur> recupererUtilisateurs(Profession p, Date d, Thematique t);
}

