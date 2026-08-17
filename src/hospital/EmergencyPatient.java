package hospital;


    // CHILD CLASS
    public class EmergencyPatient extends Patient {
        private String emergencyLevel; //Critical, Urgent

        public EmergencyPatient(String id, String name, int age, String gender, String diagnosis, String emergencyLevel) {
            super(id, name, age, gender, diagnosis, PatientCategory.EMERGENCY);
            this.emergencyLevel = emergencyLevel;
        }

        public String getEmergencyLevel() { return emergencyLevel; }
        public void setEmergencyLevel(String emergencyLevel) { this.emergencyLevel = emergencyLevel; }

        @Override
        public String getDetails() {
            return super.getDetails() + " | Emergency Level: " + emergencyLevel;
        }
    }

