package tn.esprit.examenblanc.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.examenblanc.Entities.Programme;
import tn.esprit.examenblanc.Services.I.IServiceProgramme;

@RestController
@RequestMapping("/api/programme")
@RequiredArgsConstructor
public class ProgrammeController {

    private final IServiceProgramme serviceProgramme;

    // Q2 : Ajouter Programme ET Chaine (Cascade)
    @PostMapping("/add")
    public Programme ajouterProgrammeEtChaine(@RequestBody Programme p) {
        return serviceProgramme.ajouterProgrammeEtChaine(p);
    }

    // Q3 : Ajouter Programme et affecter une Chaine existante
    @PostMapping("/add-affecter-chaine/{chId}")
    public Programme ajouterProgrammeEtAffecterChaine(@RequestBody Programme p,
                                                       @PathVariable Long chId) {
        return serviceProgramme.ajouterProgrammeEtAffecterChaine(p, chId);
    }
}
