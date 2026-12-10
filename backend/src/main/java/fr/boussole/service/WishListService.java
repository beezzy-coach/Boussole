package fr.boussole.service;

import fr.boussole.domain.ChanceAssessment;
import fr.boussole.domain.ChanceCalculator;
import fr.boussole.domain.WishListBalance;
import fr.boussole.model.Formation;
import fr.boussole.model.Student;
import fr.boussole.model.Wish;
import fr.boussole.repository.FormationRepository;
import fr.boussole.repository.StudentRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

/** Liste de vœux de l'élève : ajout, retrait, classement de chaque vœu et équilibre de la liste. */
@Service
public class WishListService {

    /** R-01 : 10 vœux au maximum, comme sur Parcoursup. */
    public static final int MAX_WISHES = 10;

    private final StudentRepository students;
    private final FormationRepository formations;
    private final ChanceCalculator calculator = new ChanceCalculator();

    public WishListService(StudentRepository students, FormationRepository formations) {
        this.students = students;
        this.formations = formations;
    }

    public record RankedWish(Formation formation, int position, ChanceAssessment assessment) {
    }

    public record WishList(List<RankedWish> wishes, WishListBalance balance) {
    }

    @Transactional(readOnly = true)
    public WishList of(Student student) {
        List<RankedWish> ranked = student.getWishes().stream()
                .map(w -> new RankedWish(w.getFormation(), w.getPosition(),
                        calculator.assess(w.getFormation().stats(), student.profile())))
                .toList();
        return new WishList(ranked, WishListBalance.of(ranked.stream().map(r -> r.assessment().chance()).toList()));
    }

    @Transactional
    public WishList add(Student student, long formationId) {
        Formation formation = formations.findById(formationId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Formation inconnue"));
        boolean already = student.getWishes().stream().anyMatch(w -> w.getFormation().getId().equals(formationId));
        if (already) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cette formation est déjà dans votre liste");
        }
        if (student.getWishes().size() >= MAX_WISHES) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,
                    "Vous avez déjà " + MAX_WISHES + " vœux : retirez-en un avant d'en ajouter");
        }
        student.getWishes().add(new Wish(student, formation, student.getWishes().size() + 1));
        return of(students.save(student));
    }

    @Transactional
    public WishList remove(Student student, long formationId) {
        boolean removed = student.getWishes().removeIf(w -> w.getFormation().getId().equals(formationId));
        if (!removed) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cette formation n'est pas dans votre liste");
        }
        // TODO: À implémenter par le développeur (BOU-005)
        // Renuméroter les positions restantes (1, 2, 3…) sans trou après un retrait.
        return of(students.save(student));
    }
}
