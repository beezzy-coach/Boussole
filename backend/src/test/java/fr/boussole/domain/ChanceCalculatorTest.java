package fr.boussole.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class ChanceCalculatorTest {

    private final ChanceCalculator calculator = new ChanceCalculator();
    private final StudentProfile general = new StudentProfile(BacType.GENERAL, Mention.BIEN);

    private static AdmissionStats stats(double accessRate, double general, double techno, double pro) {
        return new AdmissionStats(accessRate, general, techno, pro, 20, 30);
    }

    @Test
    void accessRateGivesTheStartingPoint() {
        assertThat(calculator.assess(stats(85, 90, 8, 2), general).chance()).isEqualTo(Chance.SUR);
        assertThat(calculator.assess(stats(80, 90, 8, 2), general).chance()).isEqualTo(Chance.SUR);
        assertThat(calculator.assess(stats(60, 90, 8, 2), general).chance()).isEqualTo(Chance.EQUILIBRE);
        assertThat(calculator.assess(stats(40, 90, 8, 2), general).chance()).isEqualTo(Chance.EQUILIBRE);
        assertThat(calculator.assess(stats(39.9, 90, 8, 2), general).chance()).isEqualTo(Chance.AMBITIEUX);
    }

    @Test
    void rareBacTypeMakesTheWishMoreAmbitious() {
        StudentProfile pro = new StudentProfile(BacType.PROFESSIONNEL, Mention.BIEN);
        ChanceAssessment a = calculator.assess(stats(85, 90, 8, 2), pro);
        assertThat(a.chance()).isEqualTo(Chance.EQUILIBRE);
        assertThat(a.reasons()).hasSize(2);
        assertThat(a.reasons().get(1)).contains("2 %").contains("bac professionnel");
    }

    @Test
    void ambitiousStaysAmbitious() {
        StudentProfile techno = new StudentProfile(BacType.TECHNOLOGIQUE, Mention.SANS_MENTION);
        assertThat(calculator.assess(stats(20, 97, 3, 0), techno).chance()).isEqualTo(Chance.AMBITIEUX);
    }

    @Test
    @Disabled("BOU-003")
    void expectedMentionCounts() {
        AdmissionStats fewTb = new AdmissionStats(60, 90, 8, 2, 15, 30);
        assertThat(calculator.assess(fewTb, new StudentProfile(BacType.GENERAL, Mention.TRES_BIEN)).chance())
                .isEqualTo(Chance.SUR);
        AdmissionStats manyMentions = new AdmissionStats(60, 90, 8, 2, 30, 35);
        assertThat(calculator.assess(manyMentions, new StudentProfile(BacType.GENERAL, Mention.SANS_MENTION)).chance())
                .isEqualTo(Chance.AMBITIEUX);
    }

    @Test
    void balanceAsksForSafeWishes() {
        WishListBalance b = WishListBalance.of(List.of(Chance.AMBITIEUX, Chance.EQUILIBRE, Chance.SUR));
        assertThat(b.safe()).isEqualTo(1);
        assertThat(b.message()).contains("au moins 1 vœu(x) sûr(s)");
        assertThat(WishListBalance.of(List.of()).message()).contains("Ajoutez des formations");
    }

    @Test
    @Disabled("BOU-004")
    void balanceEncouragesAmbition() {
        WishListBalance b = WishListBalance.of(List.of(Chance.SUR, Chance.SUR, Chance.EQUILIBRE));
        assertThat(b.message()).contains("ambitieux");
    }
}
