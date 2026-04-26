package tn.esprit.examenblanc.Services.Imp;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.examenblanc.Entities.Chaine;
import tn.esprit.examenblanc.Entities.Programme;
import tn.esprit.examenblanc.Entities.Utilisateur;
import tn.esprit.examenblanc.Enums.Profession;
import tn.esprit.examenblanc.Enums.Thematique;
import tn.esprit.examenblanc.Repositories.ChaineRepo;
import tn.esprit.examenblanc.Repositories.ProgRepo;
import tn.esprit.examenblanc.Repositories.UserRepo;
import tn.esprit.examenblanc.Services.I.IServiceUser;

import java.util.Date;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IServiceUser {

    private final UserRepo userRepo;
    private final ProgRepo progRepo;
    private final ChaineRepo chaineRepo;

    // ──────────────────────────────────────────────
    // Q1 : Ajouter un utilisateur
    // ──────────────────────────────────────────────
    @Override
    public Utilisateur ajouterUtilisateur(Utilisateur u) {
        return userRepo.save(u);
    }

    // ──────────────────────────────────────────────
    // Q5 : Affecter un programme favori à un utilisateur
    // ──────────────────────────────────────────────
    @Override
    public void affecterProgrammeAUtilisateur(String prNom, String usrNom) {
        Utilisateur utilisateur = userRepo.findByUsrNom(usrNom)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable : " + usrNom));
        Programme programme = progRepo.findByPrNom(prNom)
                .orElseThrow(() -> new RuntimeException("Programme introuvable : " + prNom));

        utilisateur.getProgrammes().add(programme);
        userRepo.save(utilisateur);
    }

    // ──────────────────────────────────────────────
    // Q6 : Récupérer les utilisateurs selon profession, date et thématique
    // ──────────────────────────────────────────────
    @Override
    public List<Utilisateur> recupererUtilisateurs(Profession p, Date d, Thematique t) {
        return userRepo.recupererUtilisateurs(p, d, t);
    }

    // ──────────────────────────────────────────────
    // Q8 : Désaffecter un programme d'un utilisateur
    // ──────────────────────────────────────────────
    @Override
    public void desaffecterProgrammeDeUtilisateur(String prNom, String usrNom) {
        Utilisateur utilisateur = userRepo.findByUsrNom(usrNom)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable : " + usrNom));
        Programme programme = progRepo.findByPrNom(prNom)
                .orElseThrow(() -> new RuntimeException("Programme introuvable : " + prNom));

        utilisateur.getProgrammes().remove(programme);
        userRepo.save(utilisateur);
    }

    // ──────────────────────────────────────────────
    // Q7 : Scheduler – toutes les 20 secondes
    // ──────────────────────────────────────────────
    @Scheduled(fixedRate = 20000)
    public void ordonnerChaines() {
        List<Chaine> chaines = chaineRepo.findChainesOrderedByFavorisCount();
        for (Chaine c : chaines) {
            // Compter le nombre de fois où les programmes de cette chaîne
            // sont marqués comme favoris (via les utilisateurs)
            long count = progRepo.findAll().stream()
                    .filter(p -> p.getChaine() != null && p.getChaine().getChId().equals(c.getChId()))
                    .mapToLong(p -> p.getUtilisateurs() == null ? 0 : p.getUtilisateurs().size())
                    .sum();
            log.info("Chaine : {}. Nombre de fois où les programmes de cette Chaine sont marqués comme favoris : {}",
                    c.getChNom(), count);
        }
    }
}
