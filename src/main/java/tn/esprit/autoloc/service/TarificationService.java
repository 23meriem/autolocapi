package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.tarification.StrategieTarification;

import java.util.Map;

@Service
public class TarificationService {

    // Spring injecte TOUTES les stratégies : clé = nom du bean, valeur = la stratégie
    private final Map<String, StrategieTarification> strategies;

    public TarificationService(Map<String, StrategieTarification> strategies) {
        this.strategies = strategies;
    }

    public double calculerPrix(String type, double tarifJournalier, int jours) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être positif");
        }
        StrategieTarification strategie = strategies.get(type);
        if (strategie == null) {
            throw new IllegalArgumentException(
                    "Type de tarif inconnu : " + type + " (disponibles : " + strategies.keySet() + ")");
        }
        return strategie.calculer(tarifJournalier, jours);
    }
}