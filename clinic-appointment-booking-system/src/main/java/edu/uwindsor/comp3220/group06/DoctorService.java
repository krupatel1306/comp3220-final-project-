import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    //Constructor
    public DoctorService(DoctorRepository doctorRepository,PatientRepository patientRepository,
                         AppointmentRepository appointmentRepository) {
        this.doctorRepository = Objects.requireNonNull(doctorRepository, "doctorRepository must not be null");
        this.patientRepository = Objects.requireNonNull(patientRepository, "patientRepository must not be null");
        this.appointmentRepository = Objects.requireNonNull(appointmentRepository, "appointmentRepository must not be null");
    }
