package fr.boussole.repository;

import fr.boussole.domain.Filiere;
import fr.boussole.model.Formation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FormationRepository extends JpaRepository<Formation, Long> {

    /**
     * Recherche par texte (q en minuscules, chaîne vide = tout), (nom de formation, établissement ou ville), filtres facultatifs.
     * Accents et recherche plein texte : BOU-008.
     */
    @Query("""
            SELECT f FROM Formation f
            WHERE (LOWER(f.name) LIKE CONCAT('%', :q, '%')
                   OR LOWER(f.establishment) LIKE CONCAT('%', :q, '%')
                   OR LOWER(f.city) LIKE CONCAT('%', :q, '%'))
              AND (:filiere IS NULL OR f.filiere = :filiere)
              AND (:region IS NULL OR f.region = :region)
            ORDER BY f.name, f.city
            """)
    Page<Formation> search(@Param("q") String q, @Param("filiere") Filiere filiere, @Param("region") String region,
                           Pageable pageable);
}
