import java.time.LocalDate;
import java.time.LocalTime;

public record Appointment(
        int id,
        Patient patient,
        Doctor doctor,
        LocalDate date,
        LocalTime time,
        double fee,
        Status status
) {}
