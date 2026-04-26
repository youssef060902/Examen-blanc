package tn.esprit.examenblanc.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.examenblanc.Enums.Thematique;

@Entity
@Table(name = "Chaine")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Chaine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long chId;
    private String chNom;
    @Enumerated(EnumType.STRING)
    private Thematique chTheme;
}
