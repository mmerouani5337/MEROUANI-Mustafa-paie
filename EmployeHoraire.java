import java.time.LocalDate;

public class EmployeHoraire extends Employe {

    private double tauxHoraire;
    private int heuresTravaillees;

    public EmployeHoraire(int id, String nom, String email, String departement,
                          LocalDate dateEmbauche, double tauxHoraire, int heuresTravaillees)
            throws InvalidWorkDataException {
        super(id, nom, email, departement, dateEmbauche);

        if (heuresTravaillees > 240) {
            throw new InvalidWorkDataException("Heures > 240");
        }

        this.tauxHoraire = tauxHoraire;
        this.heuresTravaillees = heuresTravaillees;
    }

    @Override
    public double calculerSalaireBrut() {
        if (heuresTravaillees <= 180) {
            return tauxHoraire * heuresTravaillees;
        } else {
            int heuresSupp = heuresTravaillees - 180;
            return (180 * tauxHoraire) + (heuresSupp * tauxHoraire * 1.25);
        }
    }

    @Override
    public double calculerNetAPayer() {
        double total = calculerSalaireBrut() + calculerPrimeAnciennete();
        return total - calculerCharges();
    }

    @Override
    public String getType() {
        return "horaire";
    }

    public double getTauxHoraire() { return tauxHoraire; }
    public int getHeuresTravaillees() { return heuresTravaillees; }
}
