package fr.boussole.web;

import fr.boussole.domain.BacType;
import fr.boussole.domain.Chance;
import fr.boussole.domain.Filiere;
import fr.boussole.domain.Mention;
import fr.boussole.domain.WishListBalance;
import fr.boussole.model.Formation;
import fr.boussole.model.Student;
import fr.boussole.service.WishListService.RankedWish;
import fr.boussole.service.WishListService.WishList;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

/** Objets échangés avec le front (JSON). */
public final class Dtos {

    private Dtos() {
    }

    /** Résumé d'une formation, pour les listes de résultats. */
    public record FormationSummaryDto(long id, String name, Filiere filiere, String filiereLabel, String establishment,
                                      String city, String region, boolean selective, double accessRate) {
        public static FormationSummaryDto of(Formation f) {
            return new FormationSummaryDto(f.getId(), f.getName(), f.getFiliere(), f.getFiliere().label(),
                    f.getEstablishment(), f.getCity(), f.getRegion(), f.isSelective(), f.getAccessRate());
        }
    }

    /** Fiche complète d'une formation. */
    public record FormationDto(long id, String parcoursupCode, String name, Filiere filiere, String filiereLabel,
                               String establishment, String city, String departmentCode, String region,
                               double latitude, double longitude, boolean selective, int capacity, int applicants,
                               double accessRate, double pctGeneral, double pctTechno, double pctPro,
                               double pctMentionTb, double pctMentionB, double pctScholarship, int session) {
        public static FormationDto of(Formation f) {
            return new FormationDto(f.getId(), f.getParcoursupCode(), f.getName(), f.getFiliere(), f.getFiliere().label(),
                    f.getEstablishment(), f.getCity(), f.getDepartmentCode(), f.getRegion(), f.getLatitude(),
                    f.getLongitude(), f.isSelective(), f.getCapacity(), f.getApplicants(), f.getAccessRate(),
                    f.getPctGeneral(), f.getPctTechno(), f.getPctPro(), f.getPctMentionTb(), f.getPctMentionB(),
                    f.getPctScholarship(), f.getSession());
        }
    }

    public record PageDto<T>(List<T> items, int page, int size, long total) {
    }

    public record ProfileDto(String displayName, String email, BacType bacType, Mention expectedMention,
                             String specialties, String city) {
        public static ProfileDto of(Student s) {
            return new ProfileDto(s.getDisplayName(), s.getEmail(), s.getBacType(), s.getExpectedMention(),
                    s.getSpecialties(), s.getCity());
        }
    }

    public record ProfileUpdateDto(@NotNull BacType bacType, @NotNull Mention expectedMention,
                                   @Size(max = 200) String specialties) {
    }

    public record WishDto(int position, FormationSummaryDto formation, Chance chance, String chanceLabel,
                          List<String> reasons) {
        public static WishDto of(RankedWish w) {
            return new WishDto(w.position(), FormationSummaryDto.of(w.formation()), w.assessment().chance(),
                    w.assessment().chance().label(), w.assessment().reasons());
        }
    }

    public record WishListDto(List<WishDto> wishes, WishListBalance balance, int maxWishes) {
        public static WishListDto of(WishList list, int max) {
            return new WishListDto(list.wishes().stream().map(WishDto::of).toList(), list.balance(), max);
        }
    }

    public record AddWishDto(@NotNull Long formationId) {
    }
}
