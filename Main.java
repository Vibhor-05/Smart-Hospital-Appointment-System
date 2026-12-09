
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HospitalService hospital = new HospitalService();

        AppointmentService service =
                new AppointmentService(hospital);

        while (true) {

            System.out.println("""
                    1. Display All Doctors
                    2. Search Doctor By Specialization
                    3. Search Patient By ID
                    4. Filter Doctors With Fees Above 600
                    5. Sort Doctors By Consultation Fee
                    6. Book Appointment
                    7. Display All Appointments
                    8. Search Appointment By ID
                    9. Exit
                    """);

            System.out.print("Enter Your Choice: ");
            try {
                int choice = Integer.parseInt(
                        sc.nextLine().strip());
                switch (choice) {
                    case 1 -> hospital.displayDoctors();
                    case 2 -> {
                        System.out.print("Enter Specialization: ");
                        String specialization = sc.nextLine().strip();
                        if (specialization.isBlank()) {
                            System.out.println("Enter a valid specialization.");
                        } else {
                            hospital.searchBySpecialization(specialization);
                        }
                    }
                    case 3 -> {
                        System.out.print("Enter Patient ID: ");
                        int id = Integer.parseInt(sc.nextLine().strip());

                        hospital.findPatient(id).ifPresentOrElse(
                                p -> {
                                    System.out.println("Patient ID: " + p.id());
                                    System.out.println("Patient Name: " + p.name());
                                },
                                () -> System.out.println("Patient not found.")
                        );
                    }
                    case 4 -> hospital.filterDoctors();
                    case 5 -> hospital.sortDoctors();
                    case 6 -> {
                        System.out.println("\n===== BOOK APPOINTMENT =====");
                        System.out.print("Enter Patient ID: ");
                        int patientId = Integer.parseInt(
                                sc.nextLine().strip());
                        System.out.print("Enter Doctor ID: ");
                        int doctorId = Integer.parseInt(
                                sc.nextLine().strip());
                        System.out.print("Enter Date (yyyy-MM-dd): ");
                        String dateInput = sc.nextLine().strip();
                        System.out.print("Enter Time (HH:mm): ");
                        String timeInput = sc.nextLine().strip();
                        if (dateInput.isBlank() || timeInput.isBlank()) {
                            System.out.println("Date and time are required.");
                            break;
                        }
                        LocalDate date = LocalDate.parse(dateInput);
                        LocalTime time = LocalTime.parse(timeInput);
                        BookingResult result = service.bookAppointment(
                                patientId, doctorId, date, time
                        );
                        String message = switch (result) {

                            case BookingResult.Success success -> {
                                service.printAppointment(
                                        success.appointment());
                                yield "Appointment booked successfully!";
                            }
                            case BookingResult.Failure failure ->
                                    failure.message();
                        };
                        System.out.println(message);
                    }
                    case 7 -> service.displayAppointments();
                    case 8 -> {
                        System.out.print("Enter Appointment ID: ");
                        int id = Integer.parseInt(sc.nextLine().strip());
                        service.findAppointment(id).ifPresentOrElse(
                                service::printAppointment,
                                () -> System.out.println("Appointment not found.")
                        );
                    }
                    case 9 -> {
                        System.out.println("Thank you! Exiting...");
                        sc.close();
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date or time format.");
            }
        }
    }
}
