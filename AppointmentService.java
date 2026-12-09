import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class AppointmentService {
    private final HospitalService hospital;
    private final List<Appointment> appointments =
            new ArrayList<>();
    private int nextId = 5001;
    public AppointmentService(HospitalService hospital) {
        this.hospital = hospital;
    }

    public BookingResult bookAppointment(
            int patientId, int doctorId,
            LocalDate date, LocalTime time) {

        Optional<Patient> patient =
                hospital.findPatient(patientId);

        Optional<Doctor> doctor =
                hospital.findDoctor(doctorId);
        if (patient.isEmpty()) {
            return new BookingResult.Failure(
                    "Invalid Patient ID");
        }
        if (doctor.isEmpty()) {
            return new BookingResult.Failure(
                    "Invalid Doctor ID");
        }
        Appointment appointment = new Appointment(
                nextId++,
                patient.get(),
                doctor.get(),
                date,
                time,
                doctor.get().fee(),
                Status.BOOKED
        );

        appointments.add(appointment);

        return new BookingResult.Success(appointment);
    }

    public Optional<Appointment> findAppointment(int id) {

        return appointments.stream()
                .filter(a -> a.id() == id)
                .findFirst();
    }

    // 3. Display All Appointments
    public void displayAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        appointments.forEach(this::printAppointment);
    }

    public void printAppointment(Appointment a) {

        DateTimeFormatter dateFormat =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        DateTimeFormatter timeFormat =
                DateTimeFormatter.ofPattern("hh:mm a");

        System.out.println("==============================");
        System.out.println("Appointment ID : " + a.id());
        System.out.println("Patient Name   : " + a.patient().name());
        System.out.println("Doctor Name    : " + a.doctor().name());
        System.out.println("Appointment    : " + a.date().format(dateFormat));
        System.out.println("Time           : " + a.time().format(timeFormat));
        System.out.println("Fee            : Rs." + a.fee());
        System.out.println("Status         : " + a.status());
        System.out.println("==============================");
    }
    public List<Appointment> getAppointments() {
        return List.copyOf(appointments);
    }
}
