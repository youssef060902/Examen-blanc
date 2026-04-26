package tn.esprit.examenblanc.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.examenblanc.Entities.Utilisateur;
import tn.esprit.examenblanc.Enums.Profession;
import tn.esprit.examenblanc.Enums.Thematique;
import tn.esprit.examenblanc.Services.I.IServiceUser;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final IServiceUser serviceUser;

    // Q1
    @PostMapping("/add")
    public Utilisateur ajouterUtilisateur(@RequestBody Utilisateur u) {
        return serviceUser.ajouterUtilisateur(u);
    }

    // Q5
    @PutMapping("/affecter-programme")
    public void affecterProgrammeAUtilisateur(@RequestParam String prNom,
                                               @RequestParam String usrNom) {
        serviceUser.affecterProgrammeAUtilisateur(prNom, usrNom);
    }

    // Q6
    @GetMapping("/recuperer")
    public List<Utilisateur> recupererUtilisateurs(@RequestParam Profession profession,
                                                    @RequestParam Date date,
                                                    @RequestParam Thematique thematique) {
        return serviceUser.recupererUtilisateurs(profession, date, thematique);
    }

    // Q8
    @DeleteMapping("/desaffecter-programme")
    public void desaffecterProgrammeDeUtilisateur(@RequestParam String prNom,
                                                   @RequestParam String usrNom) {
        serviceUser.desaffecterProgrammeDeUtilisateur(prNom, usrNom);
    }
}
