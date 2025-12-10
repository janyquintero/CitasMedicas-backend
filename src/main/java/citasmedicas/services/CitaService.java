package citasmedicas.services;

import citasmedicas.entities.Cita;
import citasmedicas.entities.Doctor;
import citasmedicas.repositories.CitaRepository;
import citasmedicas.repositories.PacienteRepository;
import citasmedicas.repositories.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CitaService {
    
    @Autowired
    private CitaRepository citaRepository;
    
    @Autowired
    private PacienteRepository pacienteRepository;
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    public Cita save(Cita cita) {
        UUID pacienteId = cita.getPaciente().getId();
        UUID doctorId = cita.getDoctor().getId();
        System.out.println("Intentando guardar cita con pacienteId: " + pacienteId + ", doctorId: " + doctorId);
        var pacienteOpt = pacienteRepository.findById(pacienteId);
        var doctorOpt = doctorRepository.findById(doctorId);
        System.out.println("¿Paciente existe? " + pacienteOpt.isPresent());
        System.out.println("¿Doctor existe? " + doctorOpt.isPresent());
        if (pacienteOpt.isEmpty() || doctorOpt.isEmpty()) {
            System.out.println("Paciente o Doctor no existe. Abortando.");
            throw new RuntimeException("Paciente o Doctor no existe");
        }
        cita.setPaciente(pacienteOpt.get());
        cita.setDoctor(doctorOpt.get());
        System.out.println("Guardando cita...");
        return citaRepository.save(cita);
    }
    
    public List<Cita> findAll() {
        return citaRepository.findAll();
    }
    
    public Optional<Cita> findById(UUID id) {
        return citaRepository.findById(id);
    }
    
    public Cita update(UUID id, Cita citaActualizada) {
        return citaRepository.findById(id)
            .map(cita -> {
                cita.setFechaHora(citaActualizada.getFechaHora());
                cita.setMotivo(citaActualizada.getMotivo());
                cita.setEstado(citaActualizada.getEstado());
                cita.setObservaciones(citaActualizada.getObservaciones());
                return citaRepository.save(cita);
            })
            .orElseThrow(() -> new RuntimeException("Cita no encontrada con id: " + id));
    }
    
    public void delete(UUID id) {
        citaRepository.deleteById(id);
    }
    
    public List<Cita> findByPacienteId(UUID pacienteId) {
        return citaRepository.findByPacienteId(pacienteId);
    }
    
    public List<Cita> findByDoctorId(UUID doctorId) {
        return citaRepository.findByDoctorId(doctorId);
    }
    
    public List<Cita> findByFechaRange(LocalDateTime inicio, LocalDateTime fin) {
        return citaRepository.findByFechaHoraBetween(inicio, fin);
    }
}
