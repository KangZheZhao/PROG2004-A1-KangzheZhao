import java.util.ArrayList;

public class KangzheZhao_A1 {
    public static void main(String[] args) {
        System.out.println("========== Part 3: Health Professional Objects ==========");
        GeneralPractitioner gp1 = new GeneralPractitioner(1001, "Dr. Emily Clark", "Family Medicine", true);
        GeneralPractitioner gp2 = new GeneralPractitioner(1002, "Dr. Michael Lee", "Family Medicine", false);
        GeneralPractitioner gp3 = new GeneralPractitioner(1003, "Dr. Sarah Wong", "Family Medicine", true);
        Cardiologist cardio1 = new Cardiologist(2001, "Dr. David Chen", "Cardiology", "Coronary Heart Disease");
        Cardiologist cardio2 = new Cardiologist(2002, "Dr. Lisa Kim", "Cardiology", "Heart Failure");

        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        cardio1.printDetails();
        cardio2.printDetails();

        System.out.println("------------------------------");

        System.out.println("\n========== Part 5: Appointment Management ==========");
        ArrayList<Appointment> appointmentList = new ArrayList<>();

        createAppointment(appointmentList, "Alice Johnson", "1234567890", "09:00", gp1);
        createAppointment(appointmentList, "Bob Williams", "0987654321", "10:30", gp2);
        createAppointment(appointmentList, "Charlie Brown", "1122334455", "14:00", cardio1);
        createAppointment(appointmentList, "Diana Prince", "5544332211", "15:30", cardio2);

        System.out.println("\n--- Step 1: All Existing Appointments ---");
        printExistingAppointments(appointmentList);

        System.out.println("\n--- Step 2: Cancel Appointment (Alice: 1234567890) ---");
        cancelBooking(appointmentList, "1234567890");

        System.out.println("\n--- Step 3: Updated Appointments After Cancellation ---");
        printExistingAppointments(appointmentList);

        System.out.println("------------------------------");
    }

    private static void createAppointment(ArrayList<Appointment> list,
                                          String patientName, String patientMobile,
                                          String timeSlot, HealthProfessional doctor) {
        if (patientName == null || patientName.trim().isEmpty() ||
                patientMobile == null || patientMobile.trim().isEmpty() ||
                timeSlot == null || timeSlot.trim().isEmpty() ||
                doctor == null) {
            System.out.println("Error: Failed to create appointment (missing required information).");
            return;
        }

        Appointment newAppt = new Appointment(patientName, patientMobile, timeSlot, doctor);
        list.add(newAppt);
        System.out.println("Success: Appointment created for " + patientName + " (Time: " + timeSlot + ")");
    }

    private static void printExistingAppointments(ArrayList<Appointment> list) {
        if (list.isEmpty()) {
            System.out.println("No appointments found in the system.");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            System.out.println("\n[Appointment " + (i + 1) + "]");
            list.get(i).printAppointmentDetails();
        }
    }

    private static void cancelBooking(ArrayList<Appointment> list, String targetMobile) {
        for (int i = 0; i < list.size(); i++) {
            Appointment appt = list.get(i);
            if (appt.getPatientMobile().equals(targetMobile)) {
                list.remove(i);
                System.out.println("Success: Appointment for mobile " + targetMobile + " has been cancelled.");
                return;
            }
        }
        System.out.println("Error: No appointment found for mobile " + targetMobile + ".");
    }
}