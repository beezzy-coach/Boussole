package fr.boussole.domain;

/**
 * Chiffres publics d'une formation pour une session (données ouvertes Parcoursup).
 * Les pourcentages sont exprimés de 0 à 100.
 *
 * @param accessRate        taux d'accès : part des candidats ayant reçu une proposition
 * @param pctGeneral        part des admis titulaires d'un bac général
 * @param pctTechno         part des admis titulaires d'un bac technologique
 * @param pctPro            part des admis titulaires d'un bac professionnel
 * @param pctMentionTb      part des admis ayant eu la mention très bien
 * @param pctMentionB       part des admis ayant eu la mention bien
 */
public record AdmissionStats(double accessRate, double pctGeneral, double pctTechno, double pctPro,
                             double pctMentionTb, double pctMentionB) {

    /** Part des admis ayant le même type de bac que la personne. */
    public double shareOf(BacType bac) {
        return switch (bac) {
            case GENERAL -> pctGeneral;
            case TECHNOLOGIQUE -> pctTechno;
            case PROFESSIONNEL -> pctPro;
        };
    }
}
