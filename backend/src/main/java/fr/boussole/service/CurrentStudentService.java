package fr.boussole.service;

import fr.boussole.model.Student;
import fr.boussole.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Élève « connecté ».
 *
 * <p>En attendant l'authentification (BOU-010), c'est toujours l'élève de démonstration
 * défini par {@code boussole.demo-student-email}.
 */
@Service
public class CurrentStudentService {

    private final StudentRepository students;
    private final String demoEmail;

    public CurrentStudentService(StudentRepository students, @Value("${boussole.demo-student-email}") String demoEmail) {
        this.students = students;
        this.demoEmail = demoEmail;
    }

    public Student get() {
        // TODO: À implémenter par le développeur (BOU-010)
        // Lire l'élève depuis le jeton de la requête au lieu de l'élève de démonstration.
        return students.findByEmail(demoEmail)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Aucun élève connecté"));
    }
}
