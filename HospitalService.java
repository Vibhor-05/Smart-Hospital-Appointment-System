
import java.util.*;
import java.util.function.*;

public class HospitalService {
    private final List<Doctor> doctors = List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );
    private final Map<Integer, Patient> patients = Map.of(
            201, new Patient(201, "Rahul"),
            202, new Patient(202, "Aman"),
            203, new Patient(203, "Priya"),
            204, new Patient(204, "Neha"),
            205, new Patient(205, "Karan")
    );
    private final Consumer<Doctor> printDoctor =
            d -> System.out.printf(
                    "%d | %s | %s | Rs.%.2f%n",
                    d.id(), d.name(),
                    d.specialization(), d.fee()
            );
    public void displayDoctors() {
        Supplier<List<Doctor>> supplier = () -> doctors;

        supplier.get().forEach(printDoctor);
    }
    public void searchBySpecialization(String specialization) {

        Predicate<Doctor> condition = d ->
                d.specialization().equalsIgnoreCase(
                        specialization.strip()
                );

        List<Doctor> result = doctors.stream()
                .filter(condition)
                .toList();

        if (result.isEmpty()) {
            System.out.println("No doctor found.");
        } else {
            result.forEach(printDoctor);
        }
    }
    public Optional<Doctor> findDoctor(int id) {
        return doctors.stream()
                .filter(d -> d.id() == id)
                .findFirst();
    }
    public Optional<Patient> findPatient(int id) {
        return Optional.ofNullable(patients.get(id));
    }
    public void filterDoctors() {
        doctors.stream()
                .filter(d -> d.fee() > 600)
                .forEach(printDoctor);
    }
    public void sortDoctors() {

        Function<Doctor, Double> getFee = Doctor::fee;

        doctors.stream()
                .sorted(Comparator.comparing(getFee))
                .forEach(printDoctor);
    }
}
