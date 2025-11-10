public class Cardiologist extends HealthProfessional {
    private String specializedIn;

    public Cardiologist() {}

    public Cardiologist(int id, String name, String department, String specializedIn) {
        super(id, name, department);
        this.specializedIn = specializedIn;
    }

    @Override
    public void printDetails() {
        System.out.println("=== Cardiologist (Heart Specialist) Details ===");
        super.printDetails();
        System.out.println("Specialized In: " + specializedIn);
        System.out.println();
    }

    public String getSpecializedIn() {
        return specializedIn;
    }

    public void setSpecializedIn(String specializedIn) {
        this.specializedIn = specializedIn;
    }
}