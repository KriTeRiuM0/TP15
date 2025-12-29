package org.example.banqueservice.controllers;

import lombok.RequiredArgsConstructor;
import org.example.banqueservice.entites.Compte;
import org.example.banqueservice.entites.TypeCompte;
import org.example.banqueservice.repositories.CompteRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Résolveurs GraphQL pour les opérations sur les comptes bancaires.
 */
@Controller
@RequiredArgsConstructor
public class CompteControllerGraphQL {

    private final CompteRepository depot;

    // ============ QUERIES ============

    @QueryMapping(name = "allComptes")
    public List<Compte> recupererTousLesComptes() {
        return depot.findAll();
    }

    @QueryMapping(name = "compteById")
    public Optional<Compte> rechercherParIdentifiant(@Argument Long id) {
        return depot.findById(id);
    }

    @QueryMapping
    public List<Compte> comptesParType(@Argument TypeCompte type) {
        return depot.findAll().stream()
                .filter(c -> c.getType() == type)
                .collect(Collectors.toList());
    }

    @QueryMapping
    public Map<String, Object> totalSolde() {
        List<Compte> tousLesComptes = depot.findAll();

        double sommeTotale = tousLesComptes.stream()
                .mapToDouble(Compte::getSolde)
                .sum();

        double moyenne = tousLesComptes.isEmpty() ? 0 : sommeTotale / tousLesComptes.size();

        double maximum = tousLesComptes.stream()
                .mapToDouble(Compte::getSolde)
                .max().orElse(0);

        double minimum = tousLesComptes.stream()
                .mapToDouble(Compte::getSolde)
                .min().orElse(0);

        Map<String, Object> statistiques = new HashMap<>();
        statistiques.put("count", tousLesComptes.size());
        statistiques.put("sum", sommeTotale);
        statistiques.put("average", moyenne);
        statistiques.put("max", maximum);
        statistiques.put("min", minimum);

        return statistiques;
    }

    // ============ MUTATIONS ============

    @MutationMapping
    public Compte saveCompte(@Argument("compte") Map<String, Object> donnees) {
        Compte nouveauCompte = Compte.builder()
                .solde((Double) donnees.get("solde"))
                .dateCreation(new Date())
                .type(TypeCompte.valueOf((String) donnees.get("type")))
                .build();

        return depot.save(nouveauCompte);
    }

    @MutationMapping
    public boolean supprimerCompte(@Argument Long id) {
        if (depot.existsById(id)) {
            depot.deleteById(id);
            return true;
        }
        return false;
    }

    @MutationMapping
    public Compte crediterCompte(@Argument Long id, @Argument Double montant) {
        return depot.findById(id).map(compte -> {
            compte.setSolde(compte.getSolde() + montant);
            return depot.save(compte);
        }).orElse(null);
    }

    @MutationMapping
    public Compte debiterCompte(@Argument Long id, @Argument Double montant) {
        return depot.findById(id).map(compte -> {
            if (compte.getSolde() >= montant) {
                compte.setSolde(compte.getSolde() - montant);
                return depot.save(compte);
            }
            return null;
        }).orElse(null);
    }
}
