package hospital;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HospitalSystemTest {
    @Test
    public void testRegister() {
        HospitalSystem hs = new HospitalSystem();
        Patient p = new Patient("1234567890123", "TestUser", 20, "Male", "Flu", PatientCategory.INPATIENT);
        assertTrue(hs.registerPatient(p));
    }

    @Test
    public void testDuplicate() {
        HospitalSystem hs = new HospitalSystem();
        hs.registerPatient(new Patient("9901011234081", "Zodwa", 30, "Female", "Covid", PatientCategory.EMERGENCY));
        // same 13-number ID again should fail
        assertFalse(hs.registerPatient(new Patient("9901011234081", "Other", 22, "Male", "Fever", PatientCategory.OUTPATIENT)));
    }

    @Test
    public void testInvalidId() {
        HospitalSystem hs = new HospitalSystem();
        // only 5 numbers - should fail
        Patient p = new Patient("12345", "A", 20, "Male", "Flu", PatientCategory.INPATIENT);
        assertFalse(hs.registerPatient(p));
    }
}