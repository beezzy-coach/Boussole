package fr.boussole.domain;

/** Ce que l'élève déclare de lui-même pour classer ses vœux. */
public record StudentProfile(BacType bac, Mention expectedMention) {
}
