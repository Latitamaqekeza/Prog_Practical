package hospital;

public class InPatient extends Patient {
    private int wardNumber;

    // Constructor - automatically sets category to INPATIENT
    public InPatient(String id, String name, int age, String gender, String diagnosis, int wardNumber) {
        super(id, name, age, gender, diagnosis, PatientCategory.INPATIENT);
        this.wardNumber = wardNumber;
    }

    // Getter and Setter for wardNumber
    public int getWardNumber() {
        return wardNumber;
    }

    public void setWardNumber(int wardNumber) {
        this.wardNumber = wardNumber;
    }

    // OVERRIDE - Child overrides parent method
    @Override
    public String getDetails() {
        return super.getDetails() + " - Ward: " + wardNumber + " (Admitted as INPATIENT)";
    }
}