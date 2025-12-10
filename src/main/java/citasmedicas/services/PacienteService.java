package citasmedicas.services;

import citasmedicas.entities.Paciente;
import citasmedicas.repositories.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PacienteService {
    
    @Autowired
    private PacienteRepository pacienteRepository;
    
    public Paciente save(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }
    
    public List<Paciente> findAll() {
        return pacienteRepository.findAll();
    }
    
    public Optional<Paciente> findById(UUID id) {
        return pacienteRepository.findById(id);
    }
    
    public Paciente update(UUID id, Paciente pacienteActualizado) {
        return pacienteRepository.findById(id)
            .map(paciente -> {
                paciente.setNombre(pacienteActualizado.getNombre());
                paciente.setEmail(pacienteActualizado.getEmail());
                paciente.setTelefono(pacienteActualizado.getTelefono());
                paciente.setFechaNacimiento(pacienteActualizado.getFechaNacimiento());
                paciente.setDireccion(pacienteActualizado.getDireccion());
                return pacienteRepository.save(paciente);
            })
            .orElseThrow(() -> new RuntimeException("Paciente no encontrado con id: " + id));
    }
    
    public void delete(UUID id) {
        pacienteRepository.deleteById(id);
    }
    
    public Optional<Paciente> findByEmail(String email) {
        return pacienteRepository.findByEmail(email);
    }
}
