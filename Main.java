import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        try {
            Employe e1 = new EmployeFixe(1, "Mustafa", "mustafa@gmail.com", "IT",
                    LocalDate.of(2020, 3, 10), 5000, 1000);

            Employe e2 = new EmployeHoraire(2, "Sara", "sara@gmail.com", "RH",
                    LocalDate.of(2022, 1, 15), 40, 190);

            System.out.println("Salaire net e1 = " + e1.calculerNetAPayer());
            System.out.println("Salaire net e2 = " + e2.calculerNetAPayer());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
