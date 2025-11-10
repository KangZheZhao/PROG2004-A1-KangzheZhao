public class Appointment {
    private String patientName;
    private String patientMobile;
    private String timeSlot;
    private HealthProfessional assignedDoctor;

    public Appointment() {}

    public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional assignedDoctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.assignedDoctor = assignedDoctor;
    }

    public void printAppointmentDetails() {
        System.out.println("=== Appointment Details ===");
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Appointment Time: " + timeSlot);
        System.out.println("Assigned Doctor Information:");
        assignedDoctor.printDetails();
    }

    public String getPatientMobile() {
        return patientMobile;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setPatientMobile(String patientMobile) {
        this.patientMobile = patientMobile;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public void setAssignedDoctor(HealthProfessional assignedDoctor) {
        this.assignedDoctor = assignedDoctor;
    }
}