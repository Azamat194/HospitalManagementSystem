# HospitalManagementSystem

A Java console exercise for Assignment 2. It uses fictional records, KZT amounts and in-memory arrays. Restarting resets all data. Use a decimal point for amounts. The assignment uses double, so fractional amounts can have rounding errors.

## Run with JDK 21

In IntelliJ IDEA open the folder containing this README and src. Select JDK 21 as the project SDK. If needed, right-click src and choose Mark Directory as > Sources Root. Open src/Main.java and run Main.main(). No external libraries are needed.

From the project root in Windows Command Prompt or a Unix shell:

```sh
javac -d out src/*.java tests/Checks.java
java -cp out Main
```

The directory shows patients 1–3 and doctors 4–6. The first appointment is printed twice to demonstrate a specialization update. Choose 1 for patients, 2 for doctors, 3 for departments, 4 for appointments, 5 for ID lookup, 6 for a charge, 7 for payment, 8 to edit a specialization or 0 to exit. Enter each response on a separate line.

## Design

Person is the direct superclass of Patient and Doctor. Object is their indirect superclass through Person. The Person array calls displayInfo on each instance, which dispatches to the subclass and prints its overridden toString. The protected id is shared with subclasses while private name and age are read through getters. The static counter assigns one sequence across both types.

Patient implements Billable and controls balance changes. Department aggregates existing doctors by copying the array while keeping the original doctor references. Appointment associates a patient with a doctor and creates its own AppointmentDetails by composition. Both Department and Appointment use the package-private Doctor.directoryEntry helper. Blank appointment details become "Not assigned".

![Domain classes and relationships](docs/UML.png)

## Reproduce the tests

After compiling, run these commands from the project root in Command Prompt or a Unix shell. The second command supplies menu inputs one line at a time.

```sh
java -cp out Checks
java -cp out Main < tests/menu.txt
```

[Object checks](docs/checks.txt) · [Menu input](tests/menu.txt) · [Console output](docs/console.txt)

| Input or action | Expected | Observed on OpenJDK 21 |
|---|---|---|
| Construct Patient, Doctor, Patient, Doctor using both constructor types | Unique sequential IDs | 1, 2, 3, 4 |
| Blank or null name, age −1 or 121, NaN salary, negative balance, missing diagnosis or specialty | Safe defaults | Unknown, age 0, amounts 0, Not assigned |
| Set name to null, age to 121, salary to −1 or infinity, specialty to blank | Keep earlier values | Mira, 120, 900, Surgery |
| 6 → 1 → 2000 on initial 5000 | 7000 | Success. Balance: 7000.0 |
| 7 → 1 → 3000 | 4000 | Success. Balance: 4000.0 |
| 7 → 1 → 5000 | Reject and keep 4000 | Rejected. Balance: 4000.0 |
| Charge and pay 0, −1, NaN, ±Infinity | Reject both | All rejected, 4000 retained |
| Pay exactly 4000 then charge Double.MAX_VALUE twice | Zero after payment, reject overflow | Zero, then maximum finite value retained |
| 1, 2, 5 → 2 | Display both lists and one matching patient | Three patients, three doctors, Arman Bek |
| 3 and 4 | Show linked doctors and all appointment details | Two departments, three visits, first links Aida and Sara on 2027-03-15 at 09:00 in room 201 |
| 8 → 4 → Cardiology, then 4 | Existing appointment reflects change | Sara Karim, Cardiology |
| Null date, empty time, blank room | Replace missing details | Not assigned at Not assigned, room Not assigned |
| 5 → 999, xyz, 6 → 4, 8 → 1, nonnumeric amount | Report errors and keep running | Unknown ID, invalid choice, role and amount errors, menu repeated |
| 0 | Normal exit | Goodbye. Exit status 0 |
