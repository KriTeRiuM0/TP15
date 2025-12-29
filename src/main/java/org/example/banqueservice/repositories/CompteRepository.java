package org.example.banqueservice.repositories;

import org.example.banqueservice.entites.Compte;
import org.example.banqueservice.entites.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour les opérations GraphQL sur les comptes.
 */
@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {

    // Somme totale des soldes
    @Query("SELECT COALESCE(SUM(c.solde), 0) FROM Compte c")
    double calculerSommeSoldes();

    // Alias pour compatibilité
    default double sumSoldes() {
        return calculerSommeSoldes();
    }

    // Moyenne des soldes
    @Query("SELECT COALESCE(AVG(c.solde), 0) FROM Compte c")
    double calculerMoyenneSoldes();

    // Comptes par type
    List<Compte> findByType(TypeCompte categorie);

    // Nombre de comptes par type
    long countByType(TypeCompte categorie);

    // Comptes avec solde supérieur à
    List<Compte> findBySoldeGreaterThan(double seuil);

    // Comptes avec solde dans une plage
    List<Compte> findBySoldeBetween(double minimum, double maximum);

    // Solde maximum
    @Query("SELECT MAX(c.solde) FROM Compte c")
    Double trouverSoldeMaximum();

    // Solde minimum
    @Query("SELECT MIN(c.solde) FROM Compte c")
    Double trouverSoldeMinimum();

    // Mise à jour du solde
    @Modifying
    @Query("UPDATE Compte c SET c.solde = :nouveauSolde WHERE c.id = :id")
    int mettreAJourSolde(@Param("id") Long id, @Param("nouveauSolde") double nouveauSolde);

    // Supprimer par type
    @Modifying
    @Query("DELETE FROM Compte c WHERE c.type = :type")
    int supprimerParType(@Param("type") TypeCompte type);
}
