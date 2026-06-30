class Patient {
    String name;
    String disease;

    Patient(String n, String d) {
        name = n;
        disease = d;
    }
}

class Hospital {

    void updateDiagnosis(Patient p) {
        p.disease = "Fever";
    }
}

public class HospitalTest {

    public static void main(String[] args) {

        Patient p1 = new Patient("Ravi", "Cold");

        Hospital h = new Hospital();

        h.updateDiagnosis(p1);

        System.out.println("Patient Name = " + p1.name);
        System.out.println("Updated Disease = " + p1.disease);
    }
}
