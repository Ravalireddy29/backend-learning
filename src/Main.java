

import java.util.*;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        // Press Opt+Enter with your caret at the highlighted text to see how
        // IntelliJ IDEA suggests fixing it.
        List<Patient> patients=new ArrayList<>();
        patients.add(new Patient("John Doe", 1));
        patients.add(new Patient("Jane Smith", 2));
        patients.add(new Patient("Alice Johnson", 3));
        HashMap<Integer, Patient> patientMap = new HashMap<>();
        patientMap.put(1, new Patient("John Doe", 1));
        patientMap.put(2,new Patient("Jane Smith", 2));
        patientMap.put(3,new Patient("Alice Johnson", 3));
        for (Patient patient : patients) {
            patient.display();
        }
        patientMap.get(2).display();
        /*Scanner scanner = new Scanner(System.in);
        System.out.print("Enter patient ID to search: ");
        int id = scanner.nextInt();
        if(patientMap.containsKey(id)) {
            patientMap.get(id).display();
        } else {
            System.out.println("Patient not found.");
        }*/
        Collections.sort(patients);
        for (Patient patient : patients) {
            patient.display();
        }
        Collections.sort(patients, new NameComparator());
        System.out.println("Patients sorted by name:");
        for (Patient patient : patients) {
            patient.display();
        }
    }


}
