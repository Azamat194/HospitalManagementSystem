import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient first = new Patient();
        first.setName("Aida Nur");
        first.setAge(28);
        first.setDiagnosis("Migraine");
        first.addCharge(5000);
        Patient[] patients = {
            first,
            new Patient("Arman Bek", 46, "Hypertension", 8500),
            new Patient("Dana Alim", 35, "Asthma", 0)
        };

        Doctor lead = new Doctor();
        lead.setName("Sara Karim");
        lead.setAge(41);
        lead.setSpecialization("Neurology");
        lead.setSalary(680000);
        Doctor[] doctors = {
            lead,
            new Doctor("Timur Asan", 50, "Cardiology", 710000),
            new Doctor("Mira Sadyk", 37, "Pulmonology", 620000)
        };

        Department[] departments = {
            new Department("Neurosciences", new Doctor[]{lead}),
            new Department("Internal Medicine", new Doctor[]{doctors[1], doctors[2]})
        };
        Appointment[] appointments = {
            new Appointment(first, lead, "2027-03-15", "09:00", "201"),
            new Appointment(patients[1], doctors[1], "2027-03-15", "10:30", "305"),
            new Appointment(patients[2], doctors[2], "2027-03-16", "14:00", "310")
        };

        Person[] people = {first, patients[1], patients[2], lead, doctors[1], doctors[2]};
        System.out.println("Hospital directory (amounts in KZT)");
        for (Person person : people) {
            person.displayInfo();
        }

        System.out.println("First appointment before specialization update:");
        appointments[0].displayInfo();
        lead.setSpecialization("Clinical Neurology");
        System.out.println("Same appointment after update:");
        appointments[0].displayInfo();

        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("\n1 Patients   2 Doctors   3 Departments   4 Appointments");
            System.out.println("5 Find by ID   6 Add charge   7 Pay bill   8 Change specialization   0 Exit");
            System.out.println("Choice:");
            if (!input.hasNextLine()) return;
            String choice = input.nextLine().strip();
            switch (choice) {
                case "1":
                    for (Patient patient : patients) patient.displayInfo();
                    break;
                case "2":
                    for (Doctor doctor : doctors) doctor.displayInfo();
                    break;
                case "3":
                    for (Department department : departments) department.displayInfo();
                    break;
                case "4":
                    for (Appointment appointment : appointments) appointment.displayInfo();
                    break;
                case "5":
                case "6":
                case "7":
                case "8":
                    handlePerson(input, choice, people);
                    break;
                case "0":
                    System.out.println("Goodbye.");
                    return;
                default:
                    System.out.println("Invalid choice. Enter 0 to 8.");
            }
        }
    }

    private static void handlePerson(Scanner input, String choice, Person[] people) {
        System.out.println("Enter person ID:");
        if (!input.hasNextLine()) return;
        String id = input.nextLine().strip();
        Person selected = null;
        for (Person person : people) {
            if (String.valueOf(person.getId()).equals(id)) {
                selected = person;
                break;
            }
        }
        if (selected == null) {
            System.out.println("Unknown ID.");
        } else if (choice.equals("5")) {
            selected.displayInfo();
        } else if (choice.equals("8")) {
            if (!(selected instanceof Doctor)) {
                System.out.println("Select a doctor ID.");
                return;
            }
            Doctor doctor = (Doctor) selected;
            System.out.println("New specialization:");
            if (!input.hasNextLine()) return;
            boolean updated = doctor.setSpecialization(input.nextLine());
            System.out.println(updated ? "Specialization updated." : "Specialization cannot be blank.");
        } else if (selected instanceof Patient) {
            Patient patient = (Patient) selected;
            System.out.println("Amount in KZT (use a decimal point):");
            if (!input.hasNextLine()) return;
            Scanner line = new Scanner(input.nextLine()).useLocale(Locale.US);
            if (!line.hasNextDouble()) {
                System.out.println("Invalid amount.");
                return;
            }
            double amount = line.nextDouble();
            if (line.hasNext()) {
                System.out.println("Enter one amount.");
                return;
            }
            Billable account = patient;
            boolean ok = choice.equals("6") ? account.addCharge(amount) : account.payBill(amount);
            System.out.println((ok ? "Success. Balance: " : "Rejected. Balance: ")
                    + patient.getOutstandingBalance());
        } else {
            System.out.println("Select a patient ID.");
        }
    }
}
