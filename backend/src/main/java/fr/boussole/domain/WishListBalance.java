package fr.boussole.domain;

import java.util.Collection;

/**
 * Indicateur d'équilibre d'une liste de vœux (règle R-06).
 *
 * @param safe       nombre de vœux sûrs
 * @param balanced   nombre de vœux équilibrés
 * @param ambitious  nombre de vœux ambitieux
 * @param message    conseil en une phrase
 */
public record WishListBalance(int safe, int balanced, int ambitious, String message) {

    /** R-06 : au moins 2 vœux sûrs conseillés. */
    public static final int MIN_SAFE = 2;

    public static WishListBalance of(Collection<Chance> chances) {
        int safe = (int) chances.stream().filter(c -> c == Chance.SUR).count();
        int balanced = (int) chances.stream().filter(c -> c == Chance.EQUILIBRE).count();
        int ambitious = (int) chances.stream().filter(c -> c == Chance.AMBITIEUX).count();

        String message;
        if (chances.isEmpty()) {
            message = "Ajoutez des formations à votre liste pour voir son équilibre.";
        } else if (safe < MIN_SAFE) {
            message = "Ajoutez au moins " + (MIN_SAFE - safe) + " vœu(x) sûr(s) pour vous assurer une proposition.";
        } else {
            // TODO: À implémenter par le développeur (BOU-004)
            // Encourager l'ambition : si aucun vœu ambitieux, proposer d'en ajouter au moins un.
            message = "Votre liste est équilibrée.";
        }
        return new WishListBalance(safe, balanced, ambitious, message);
    }
}
