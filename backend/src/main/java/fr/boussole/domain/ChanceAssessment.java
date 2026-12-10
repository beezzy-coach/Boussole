package fr.boussole.domain;

import java.util.List;

/** Classement d'un vœu et ses raisons, dans l'ordre du calcul (règle R-05 : pas de boîte noire). */
public record ChanceAssessment(Chance chance, List<String> reasons) {

    public ChanceAssessment {
        reasons = List.copyOf(reasons);
    }
}
