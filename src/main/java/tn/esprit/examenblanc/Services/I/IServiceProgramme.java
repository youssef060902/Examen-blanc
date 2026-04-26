package tn.esprit.examenblanc.Services.I;

import tn.esprit.examenblanc.Entities.Programme;

public interface IServiceProgramme {
    Programme ajouterProgrammeEtChaine(Programme p);
    Programme ajouterProgrammeEtAffecterChaine(Programme p, Long chId);
}

