package fr.boussole.model;

import fr.boussole.domain.BacType;
import fr.boussole.domain.Mention;
import fr.boussole.domain.StudentProfile;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "display_name", nullable = false)
    private String displayName;

    @Enumerated(EnumType.STRING)
    @Column(name = "bac_type", nullable = false)
    private BacType bacType;

    @Enumerated(EnumType.STRING)
    @Column(name = "expected_mention", nullable = false)
    private Mention expectedMention;

    private String specialties;
    private String city;
    private Double latitude;
    private Double longitude;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC")
    private List<Wish> wishes = new ArrayList<>();

    protected Student() {
        // pour JPA
    }

    public Student(String email, String displayName, BacType bacType, Mention expectedMention) {
        this.email = email;
        this.displayName = displayName;
        this.bacType = bacType;
        this.expectedMention = expectedMention;
    }

    public StudentProfile profile() {
        return new StudentProfile(bacType, expectedMention);
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getDisplayName() { return displayName; }
    public BacType getBacType() { return bacType; }
    public void setBacType(BacType bacType) { this.bacType = bacType; }
    public Mention getExpectedMention() { return expectedMention; }
    public void setExpectedMention(Mention expectedMention) { this.expectedMention = expectedMention; }
    public String getSpecialties() { return specialties; }
    public void setSpecialties(String specialties) { this.specialties = specialties; }
    public String getCity() { return city; }
    public Double getLatitude() { return latitude; }
    public Double getLongitude() { return longitude; }
    public List<Wish> getWishes() { return wishes; }
}
