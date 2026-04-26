package tn.esprit.examenblanc.Entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.examenblanc.Enums.Profession;
import tn.esprit.examenblanc.Enums.Thematique;

import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "Utilisateur")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Utilisateur  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String usrNom;
    private Date usrDateInscription;
    @Enumerated(EnumType.STRING)
    private Profession profession;

    @ManyToMany(cascade = CascadeType.ALL)
    private Set<Programme> programmes;



}
