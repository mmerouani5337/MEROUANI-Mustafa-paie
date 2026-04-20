import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Employe implements IPaye {

    private int id;
    private String nom;
    private String email;
    private String departement;
    private LocalDate dateEmbauche;

    public Employe(int id, String nom, String email, String departement, LocalDate dateEmbauche) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.departement = departement;
        this.dateEmbauche = dateEmbauche;
    }

    public int getAnciennete() {
        return (int) ChronoUnit.YEARS.between(dateEmbauche, LocalDate.now());
    }

    @Override
    public double calculerPrimeAnciennete() {
        double brut = calculerSalaireBrut();
        int anc = getAnciennete();

        if (anc < 2) return 0;
        else if (anc <= 5) return brut * 0.05;
        else return brut * 0.10;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public String getDepartement() { return departement; }
    public LocalDate getDateEmbauche() { return dateEmbauche; }

    public abstract String getType();
}
