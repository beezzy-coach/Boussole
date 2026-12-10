package fr.boussole.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe un vœu en « sûr », « équilibré » ou « ambitieux » (règles R-02 à R-04 du cahier des charges).
 *
 * <p>Classe pure : aucune dépendance à Spring ni à la base.
 */
public class ChanceCalculator {

    /** R-02 : à partir de ce taux d'accès (%), le vœu part « sûr ». */
    public static final double SAFE_ACCESS_RATE = 80.0;

    /** R-02 : sous ce taux d'accès (%), le vœu part « ambitieux ». */
    public static final double AMBITIOUS_ACCESS_RATE = 40.0;

    /** R-03 : si moins de ce pourcentage des admis ont le même bac, le vœu devient plus ambitieux. */
    public static final double RARE_BAC_SHARE = 10.0;

    public ChanceAssessment assess(AdmissionStats stats, StudentProfile student) {
        List<String> reasons = new ArrayList<>();

        Chance chance;
        if (stats.accessRate() >= SAFE_ACCESS_RATE) {
            chance = Chance.SUR;
        } else if (stats.accessRate() >= AMBITIOUS_ACCESS_RATE) {
            chance = Chance.EQUILIBRE;
        } else {
            chance = Chance.AMBITIEUX;
        }
        reasons.add(String.format("Taux d'accès de %.0f %% : point de départ « %s ».", stats.accessRate(), chance.label()));

        double share = stats.shareOf(student.bac());
        if (share < RARE_BAC_SHARE) {
            chance = chance.harder();
            reasons.add(String.format("Seulement %.0f %% des admis ont un %s : un cran plus ambitieux.",
                    share, student.bac().label().toLowerCase()));
        }

        // TODO: À implémenter par le développeur (BOU-003)
        // R-04 : la mention attendue compte.
        //  - mention TRES_BIEN et formation où moins de 30 % des admis ont TB : un cran plus sûr ;
        //  - SANS_MENTION et formation où plus de 50 % des admis ont B ou TB : un cran plus ambitieux.
        // Ajouter une raison lisible dans chaque cas.

        return new ChanceAssessment(chance, reasons);
    }
}
