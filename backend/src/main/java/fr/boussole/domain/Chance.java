package fr.boussole.domain;

/**
 * Classement indicatif d'un vœu (règle R-03). Ce n'est PAS une probabilité d'admission :
 * Boussole ne connaît ni les notes ni les dossiers des autres candidats.
 */
public enum Chance {
    SUR("Vœu sûr"),
    EQUILIBRE("Vœu équilibré"),
    AMBITIEUX("Vœu ambitieux");

    private final String label;

    Chance(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    /** Un cran plus ambitieux (AMBITIEUX reste AMBITIEUX). */
    public Chance harder() {
        return this == SUR ? EQUILIBRE : AMBITIEUX;
    }

    /** Un cran plus sûr (SUR reste SUR). */
    public Chance easier() {
        return this == AMBITIEUX ? EQUILIBRE : SUR;
    }
}
