package tn.esprit.examenblanc.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Table(name = "Programme")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Programme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long prId;
    private String prNom;

    @ManyToMany(mappedBy ="programmes", cascade = CascadeType.ALL)
    private Set<Utilisateur> utilisateurs;

    @ManyToOne(cascade = CascadeType.ALL)
    private Chaine chaine;



}
