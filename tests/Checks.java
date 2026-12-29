public class Checks {
    private static void check(boolean result, String label) {
        if (!result) throw new AssertionError(label);
        System.out.println("PASS " + label);
    }

    public static void main(String[] args) {
        Patient a = new Patient();
        Doctor b = new Doctor(" ", -1, null, Double.NaN);
        Patient c = new Patient(null, 121, " ", -1);
        Doctor d = new Doctor();
        check(a.getId() == 1 && b.getId() == 2 && c.getId() == 3 && d.getId() == 4,
                "shared IDs 1, 2, 3, 4");
        check(b.getName().equals("Unknown") && b.getAge() == 0 && b.getSalary() == 0
                && b.getSpecialization().equals("Not assigned") && c.getName().equals("Unknown")
                && c.getAge() == 0 && c.getDiagnosis().equals("Not assigned")
                && c.getOutstandingBalance() == 0, "safe constructor defaults");
        b.setName("Mira");
        b.setAge(120);
        b.setSalary(900);
        b.setSpecialization("Surgery");
        b.setName(null);
        b.setAge(121);
        b.setSalary(-1);
        b.setSalary(Double.POSITIVE_INFINITY);
        b.setSpecialization(" ");
        check(b.getAge() == 120 && b.getName().equals("Mira") && b.getSalary() == 900
                && b.getSpecialization().equals("Surgery"), "invalid setters preserve values");
        check(a.addCharge(5000) && a.addCharge(2000) && a.getOutstandingBalance() == 7000, "charge 7000");
        check(a.payBill(3000) && a.getOutstandingBalance() == 4000, "payment 4000");
        for (double x : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            check(!a.addCharge(x) && !a.payBill(x) && a.getOutstandingBalance() == 4000, "reject " + x);
        }
        check(!a.payBill(5000) && a.getOutstandingBalance() == 4000, "overpayment rejected");
        check(a.payBill(4000) && a.getOutstandingBalance() == 0, "exact payment");
        check(a.addCharge(Double.MAX_VALUE) && !a.addCharge(Double.MAX_VALUE)
                && a.getOutstandingBalance() == Double.MAX_VALUE, "overflow rejected");
        check(new AppointmentDetails(null, "", " ").toString().equals(
                "Not assigned at Not assigned, room Not assigned"), "blank details");
    }
}
