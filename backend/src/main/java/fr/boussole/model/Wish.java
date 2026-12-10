package fr.boussole.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/** Un vœu de la liste de l'élève (formation + position dans la liste). */
@Entity
@Table(name = "wish")
public class Wish {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "formation_id")
    private Formation formation;

    @Column(nullable = false)
    private int position;

    protected Wish() {
        // pour JPA
    }

    public Wish(Student student, Formation formation, int position) {
        this.student = student;
        this.formation = formation;
        this.position = position;
    }

    public Formation getFormation() { return formation; }
    public int getPosition() { return position; }
}
