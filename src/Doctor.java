public class Doctor extends Person {
    private String specialization = "Not assigned";
    private double salary;

    public Doctor() {
        super();
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        setSpecialization(specialization);
        setSalary(salary);
    }

    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }

    public boolean setSpecialization(String specialization) {
        if (specialization == null || specialization.isBlank()) {
            return false;
        }
        this.specialization = specialization.strip();
        return true;
    }

    public void setSalary(double salary) {
        if (Double.isFinite(salary) && salary >= 0) {
            this.salary = salary;
        }
    }

    // Package-private helper used by Department and Appointment.
    String directoryEntry() {
        return "Doctor #" + id + " " + getName() + ", " + specialization;
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return directoryEntry() + ", age " + getAge() + ", salary: " + salary;
    }
}
