package tn.esprit.examenblanc.Services.I;

import tn.esprit.examenblanc.Entities.Utilisateur;
import tn.esprit.examenblanc.Enums.Profession;
import tn.esprit.examenblanc.Enums.Thematique;

import java.util.Date;
import java.util.List;

public interface IServiceUser {
    Utilisateur ajouterUtilisateur(Utilisateur u);

    void affecterProgrammeAUtilisateur(String prNom, String usrNom);

    List<Utilisateur> recupererUtilisateurs(Profession p, Date d, Thematique t);

    void desaffecterProgrammeDeUtilisateur(String prNom, String usrNom);
}

