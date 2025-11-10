public class GeneralPractitioner extends HealthProfessional {
    private boolean homeVisitAvailable;

    public GeneralPractitioner() {}

    public GeneralPractitioner(int id, String name, String department, boolean homeVisitAvailable) {
        super(id, name, department);
        this.homeVisitAvailable = homeVisitAvailable;
    }

    @Override
    public void printDetails() {
        System.out.println("=== General Practitioner (GP) Details ===");
        super.printDetails();
        System.out.println("Home Visit Available: " + (homeVisitAvailable ? "Yes" : "No"));
        System.out.println();
    }

    public boolean isHomeVisitAvailable() {
        return homeVisitAvailable;
    }

    public void setHomeVisitAvailable(boolean homeVisitAvailable) {
        this.homeVisitAvailable = homeVisitAvailable;
    }
}