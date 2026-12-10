package fr.boussole.web;

import fr.boussole.domain.Filiere;
import fr.boussole.repository.FormationRepository;
import fr.boussole.web.Dtos.FormationDto;
import fr.boussole.web.Dtos.FormationSummaryDto;
import fr.boussole.web.Dtos.PageDto;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.util.List;
import java.util.Locale;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** Recherche et fiches de formations (données publiques, sans compte). */
@RestController
@RequestMapping("/api/formations")
public class FormationController {

    private final FormationRepository formations;

    public FormationController(FormationRepository formations) {
        this.formations = formations;
    }

    /** GET /api/formations?q=informatique&filiere=BUT&region=Occitanie&page=0&size=20 */
    @GetMapping
    public PageDto<FormationSummaryDto> search(@RequestParam(defaultValue = "") String q,
                                               @RequestParam(required = false) Filiere filiere,
                                               @RequestParam(required = false) String region,
                                               @RequestParam(defaultValue = "0") @Min(0) int page,
                                               @RequestParam(defaultValue = "20") @Min(1) @Max(50) int size) {
        Page<FormationSummaryDto> result = formations
                .search(q.strip().toLowerCase(Locale.FRENCH), filiere, region, PageRequest.of(page, size))
                .map(FormationSummaryDto::of);
        return new PageDto<>(result.getContent(), page, size, result.getTotalElements());
    }

    @GetMapping("/{id}")
    public FormationDto get(@PathVariable long id) {
        return formations.findById(id).map(FormationDto::of)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Formation inconnue : " + id));
    }

    /** GET /api/formations/compare?ids=1,2,3 */
    @GetMapping("/compare")
    public List<FormationDto> compare(@RequestParam List<Long> ids) {
        // TODO: À implémenter par le développeur (BOU-012)
        // Renvoyer les fiches dans l'ordre demandé ; 2 à 4 formations ; 400 sinon, 404 si un id est inconnu.
        throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED, "Comparateur : BOU-012");
    }
}
