package tn.esprit.autoloc.Entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "agence")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class Agence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 20)
    private String nom;

    @Column(nullable = false, length = 20)
    private String ville;

    @Column(nullable = false, length = 20)
    private String adresse;

    @Column(nullable = false, length = 20)
    private String telephone;

}
