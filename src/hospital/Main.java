package hospital;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HospitalSystem hospitalSystem = new HospitalSystem();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- HOSPITAL SYSTEM ---");
            System.out.println("1. Register Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            choice = Integer.parseInt(scanner.nextLine());

            if (choice == 1) {
                // ID validation
                System.out.print("Enter ID (13 numbers): ");
                String id = scanner.nextLine().trim();
                while (!id.matches("\\d{13}")) {
                    System.out.print("Invalid! Must be 13 numbers. Enter again: ");
                    id = scanner.nextLine().trim();
                }

                System.out.print("Enter Name: ");
                String name = scanner.nextLine();

                System.out.print("Enter Age: ");
                int age = Integer.parseInt(scanner.nextLine());

                System.out.print("Enter Gender: ");
                String gender = scanner.nextLine();

                System.out.print("Enter Diagnosis: ");
                String diagnosis = scanner.nextLine();

                System.out.print("Enter Category (INPATIENT/OUTPATIENT/EMERGENCY): ");
                String catInput = scanner.nextLine().toUpperCase();
                PatientCategory category = PatientCategory.valueOf(catInput);

                // ===== THIS IS WHERE YOUR CODE GOES =====
                if (category == PatientCategory.INPATIENT) {
                    System.out.print("Enter Ward Number: ");
                    int ward = Integer.parseInt(scanner.nextLine());
                    InPatient ip = new InPatient(id, name, age, gender, diagnosis, ward);
                    hospitalSystem.registerPatient(ip);
                    System.out.println(ip.getDetails());

                } else if (category == PatientCategory.OUTPATIENT) {

                    // >>> YOUR CODE STARTS HERE <<<
                    System.out.print("Enter appointment date: ");
                    String date = scanner.nextLine();

                    // id is already validated for 13 numbers
                    OutPatient op = new OutPatient(id, name, age, gender, diagnosis, date);
                    hospitalSystem.registerPatient(op);
                    System.out.println(op.getDetails());
                    // >>> YOUR CODE ENDS HERE <<<

                } else {
                    System.out.print("Enter Emergency Level: ");
                    String level = scanner.nextLine();
                    EmergencyPatient ep = new EmergencyPatient(id, name, age, gender, diagnosis, level);
                    hospitalSystem.registerPatient(ep);
                    System.out.println(ep.getDetails());
                }

            } else if (choice == 2) {
                for (Patient p : hospitalSystem.getAllPatients()) {
                    System.out.println(p.getDetails());
                }
            }

        } while (choice != 3);
    }
}