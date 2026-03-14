import java.util.Comparator;

public class Patient implements Comparable<Patient> {
    private String name;
    private int id;
    public Patient(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    void display() {
        System.out.println("Patient Name: " + name+ " Patient ID: " + id);
    }
    @Override
    public int compareTo(Patient other) {
        return this.id - other.id; // Sort by ID
    }
}
class NameComparator implements Comparator<Patient> {
    @Override
    public int compare(Patient p1, Patient p2) {
        return p1.getName().compareTo(p2.getName());
        //alternatively, you can use:
        //return p1.getName().compareToIgnoreCase(p2.getName());
    }
}
