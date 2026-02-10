package ch.tecost.prep;

public class Main {
    public static void main(String[] args) {
        PatientService service = new PatientService();

        Patient p = service.create("Juan Sebastian Suarez", "juan@example.com");
        System.out.println("Inserted: " + p);

        System.out.println("All patients:");
        service.list().forEach(System.out::println);

        Jpa.close();
    }
}
