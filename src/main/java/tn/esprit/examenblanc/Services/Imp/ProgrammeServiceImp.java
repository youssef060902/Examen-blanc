package tn.esprit.examenblanc.Services.Imp;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.examenblanc.Entities.Chaine;
import tn.esprit.examenblanc.Entities.Programme;
import tn.esprit.examenblanc.Repositories.ChaineRepo;
import tn.esprit.examenblanc.Repositories.ProgRepo;
import tn.esprit.examenblanc.Services.I.IServiceProgramme;

@Service
@RequiredArgsConstructor
public class ProgrammeServiceImp implements IServiceProgramme {

    private final ProgRepo progRepo;
    private final ChaineRepo chaineRepo;

    // ──────────────────────────────────────────────
    // Q2 : Ajouter un Programme ET sa Chaine en même temps (Cascade)
    // ──────────────────────────────────────────────
    @Override
    public Programme ajouterProgrammeEtChaine(Programme p) {
        // La Chaine est embarquée dans l'objet Programme (cascade = ALL)
        return progRepo.save(p);
    }

    // ──────────────────────────────────────────────
    // Q3 : Ajouter un Programme et lui affecter une Chaine existante
    // ──────────────────────────────────────────────
    @Override
    public Programme ajouterProgrammeEtAffecterChaine(Programme p, Long chId) {
        Chaine chaine = chaineRepo.findById(chId)
                .orElseThrow(() -> new RuntimeException("Chaine introuvable avec l'id : " + chId));
        p.setChaine(chaine);
        return progRepo.save(p);
    }
}
