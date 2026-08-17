package hospital;

import java.util.ArrayList;

public class HospitalSystem {
    private ArrayList<Patient> patients = new ArrayList<>();

    public boolean registerPatient(Patient patient) {
        if (patient == null) return false;
        // ID must be exactly 13 NUMBERS
        if (patient.getId() == null || !patient.getId().matches("\\d{13}")) {
            return false;
        }
        for (Patient p : patients) {
            if (p.getId().equals(patient.getId())) {
                return false; // duplicate ID
            }
        }
        patients.add(patient);
        return true;
    }

    public ArrayList<Patient> getAllPatients() {
        return patients;
    }

    public Patient findPatient(String id) {
        for (Patient p : patients) {
            if (p.getId().equals(id)) return p;
        }
        return null;
    }

    public boolean deletePatient(String id) {
        Patient p = findPatient(id);
        if (p != null) {
            patients.remove(p);
            return true;
        }
        return false;
    }
}