public class Patient {
    private String name;
    private int id;
    public Patient(String name, int id) {
        this.name = name;
        this.id = id;
    }
    void display() {
        System.out.println("Patient Name: " + name+ " Patient ID: " + id);
    }
}
