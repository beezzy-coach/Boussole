package fr.boussole.domain;

/** Grandes familles de formations post-bac proposées sur Parcoursup. */
public enum Filiere {
    LICENCE("Licence"),
    BUT("BUT"),
    BTS("BTS"),
    CPGE("Classe préparatoire"),
    ECOLE_INGENIEUR("École d'ingénieurs"),
    ECOLE_COMMERCE("École de commerce"),
    SANTE("Formation de santé"),
    AUTRE("Autre formation");

    private final String label;

    Filiere(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
