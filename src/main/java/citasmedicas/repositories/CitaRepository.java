package citasmedicas.repositories;

import citasmedicas.entities.Cita;
import citasmedicas.entities.Paciente;
import citasmedicas.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface CitaRepository extends JpaRepository<Cita, UUID> {
    List<Cita> findByPaciente(Paciente paciente);
    List<Cita> findByDoctor(Doctor doctor);
    List<Cita> findByPacienteId(UUID pacienteId);
    List<Cita> findByDoctorId(UUID doctorId);
    List<Cita> findByFechaHoraBetween(LocalDateTime inicio, LocalDateTime fin);
}
