package fr.boussole.domain;

/** Série de baccalauréat de la personne (ou des admis d'une formation). */
public enum BacType {
    GENERAL("Bac général"),
    TECHNOLOGIQUE("Bac technologique"),
    PROFESSIONNEL("Bac professionnel");

    private final String label;

    BacType(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
