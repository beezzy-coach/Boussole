package fr.boussole.domain;

/** Mention au bac attendue (déclarée par l'élève, d'après ses moyennes). */
public enum Mention {
    SANS_MENTION("Sans mention"),
    ASSEZ_BIEN("Assez bien"),
    BIEN("Bien"),
    TRES_BIEN("Très bien");

    private final String label;

    Mention(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
