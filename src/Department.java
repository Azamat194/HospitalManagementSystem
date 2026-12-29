public class Department {
    private final String name;
    private final Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = name;
        this.doctors = doctors.clone(); // Same doctors, separate array.
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            System.out.println("  " + doctor.directoryEntry());
        }
    }
}
