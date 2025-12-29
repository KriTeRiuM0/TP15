package org.example.banqueservice.entites;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

/**
 * Entité représentant un compte bancaire pour l'API GraphQL.
 */
@Entity
@Table(name = "tbl_comptes_graphql")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_compte")
    private Long id;

    @Column(name = "montant_solde", nullable = false)
    private double solde;

    @Temporal(TemporalType.DATE)
    @Column(name = "dt_ouverture")
    private Date dateCreation;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_compte", length = 15)
    private TypeCompte type;

    // Méthodes de calcul
    public double calculerInterets(double tauxAnnuel) {
        if (type == TypeCompte.EPARGNE && tauxAnnuel > 0) {
            return solde * (tauxAnnuel / 100);
        }
        return 0;
    }

    public boolean estActif() {
        return solde > 0;
    }

    public String formaterSolde() {
        return String.format("%.2f MAD", solde);
    }

    // Factory method
    public static Compte creerCompteEpargne(double montantInitial) {
        return Compte.builder()
                .solde(montantInitial)
                .dateCreation(new Date())
                .type(TypeCompte.EPARGNE)
                .build();
    }

    public static Compte creerCompteCourant(double montantInitial) {
        return Compte.builder()
                .solde(montantInitial)
                .dateCreation(new Date())
                .type(TypeCompte.COURANT)
                .build();
    }
}