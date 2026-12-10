package fr.boussole.model;

import fr.boussole.domain.AdmissionStats;
import fr.boussole.domain.Filiere;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Une formation et ses chiffres publics d'admission (une session Parcoursup). Lecture seule côté API. */
@Entity
@Table(name = "formation")
public class Formation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "parcoursup_code", nullable = false, unique = true)
    private String parcoursupCode;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Filiere filiere;

    @Column(nullable = false)
    private String establishment;

    @Column(nullable = false)
    private String city;

    @Column(name = "department_code", nullable = false)
    private String departmentCode;

    @Column(nullable = false)
    private String region;

    private double latitude;
    private double longitude;
    private boolean selective;
    private int capacity;
    private int applicants;

    @Column(name = "access_rate")
    private double accessRate;

    @Column(name = "pct_general")
    private double pctGeneral;

    @Column(name = "pct_techno")
    private double pctTechno;

    @Column(name = "pct_pro")
    private double pctPro;

    @Column(name = "pct_mention_tb")
    private double pctMentionTb;

    @Column(name = "pct_mention_b")
    private double pctMentionB;

    @Column(name = "pct_scholarship")
    private double pctScholarship;

    private int session;

    protected Formation() {
        // pour JPA
    }

    /** Constructeur pour les tests. */
    public Formation(String parcoursupCode, String name, Filiere filiere, String establishment, String city,
                     double accessRate, double pctGeneral, double pctTechno, double pctPro) {
        this.parcoursupCode = parcoursupCode;
        this.name = name;
        this.filiere = filiere;
        this.establishment = establishment;
        this.city = city;
        this.departmentCode = "00";
        this.region = "Test";
        this.accessRate = accessRate;
        this.pctGeneral = pctGeneral;
        this.pctTechno = pctTechno;
        this.pctPro = pctPro;
        this.session = 2025;
    }

    public AdmissionStats stats() {
        return new AdmissionStats(accessRate, pctGeneral, pctTechno, pctPro, pctMentionTb, pctMentionB);
    }

    public Long getId() { return id; }
    public String getParcoursupCode() { return parcoursupCode; }
    public String getName() { return name; }
    public Filiere getFiliere() { return filiere; }
    public String getEstablishment() { return establishment; }
    public String getCity() { return city; }
    public String getDepartmentCode() { return departmentCode; }
    public String getRegion() { return region; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isSelective() { return selective; }
    public int getCapacity() { return capacity; }
    public int getApplicants() { return applicants; }
    public double getAccessRate() { return accessRate; }
    public double getPctGeneral() { return pctGeneral; }
    public double getPctTechno() { return pctTechno; }
    public double getPctPro() { return pctPro; }
    public double getPctMentionTb() { return pctMentionTb; }
    public double getPctMentionB() { return pctMentionB; }
    public double getPctScholarship() { return pctScholarship; }
    public int getSession() { return session; }
}
