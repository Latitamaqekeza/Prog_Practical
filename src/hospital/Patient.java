package hospital;

public class Patient {
    private String id;
    private String name;
    private int age;
    private String gender;
    private String diagnosis;
    private PatientCategory category; // NEW FIELD

    public Patient(String id, String name, int age, String gender, String diagnosis, PatientCategory category) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.diagnosis = diagnosis;
        this.category = category;
    }

    // ===== GETTERS =====
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getDiagnosis() { return diagnosis; }
    public PatientCategory getCategory() { return category; } // NEW GETTER

    // ===== SETTERS =====
    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGender(String gender) { this.gender = gender; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public void setCategory(PatientCategory category) { this.category = category; } // NEW SETTER

    public String getDetails() {
        return id + " | " + name + " | " + age + " | " + gender + " | " + diagnosis + " | " + category;
    }
}