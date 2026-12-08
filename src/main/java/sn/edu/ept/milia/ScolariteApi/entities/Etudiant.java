package sn.edu.ept.milia.ScolariteApi.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "etudiant")
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identifiant de l'étudiant", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    private String nom;
    private String prenom;
    private String adresse;
    private String telephone;

    @Column(unique = true)
    private String email;

    // Mot de passe de démonstration uniquement : à hacher avant toute utilisation réelle.
    private String password;

    @Schema(description = "Date de naissance de l'étudiant")
    private LocalDate dateNaissance;

    private LocalDateTime dateModification;

    private boolean IsSenegalais;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @Override
    public String toString() {
        return "id : " + id + ", prenom : " + prenom + ", nom : " + nom
                + ", email : " + email + ", senegalais : " + isIsSenegalais();
    }
}
