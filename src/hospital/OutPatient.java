package hospital;

public class OutPatient extends Patient {
    private String appointmentDate;

    // Constructor - always OUTPATIENT
    public OutPatient(String id, String name, int age, String gender, String diagnosis, String appointmentDate) {
        super(id, name, age, gender, diagnosis, PatientCategory.OUTPATIENT);
        this.appointmentDate = appointmentDate;
    }

    // Getter and Setter
    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    // CHILD overrides PARENT - this is required for marks
    @Override
    public String getDetails() {
        return super.getDetails() + " | Appointment: " + appointmentDate;
    }
}

