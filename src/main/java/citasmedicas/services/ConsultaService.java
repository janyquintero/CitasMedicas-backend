  
package citasmedicas.services;

import citasmedicas.entities.Consulta;
import citasmedicas.repositories.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ConsultaService {
    
    @Autowired
    private ConsultaRepository consultaRepository;
    
    @Autowired
    private citasmedicas.repositories.CitaRepository citaRepository;

    public Consulta save(Consulta consulta) {
        Consulta savedConsulta = consultaRepository.save(consulta);
        // Actualizar el estatus de la cita a COMPLETADA después de guardar la consulta
        if (savedConsulta.getCita() != null) {
            var citaOpt = citaRepository.findById(savedConsulta.getCita().getId());
            if (citaOpt.isPresent()) {
                var cita = citaOpt.get();
                cita.setEstado(citasmedicas.entities.Cita.EstadoCita.COMPLETADA);
                citaRepository.save(cita);
            }
        }
        return savedConsulta;
    }
    
    public List<Consulta> findAll() {
        return consultaRepository.findAll();
    }
    
    public Optional<Consulta> findById(UUID id) {
        return consultaRepository.findById(id);
    }
    
    public Optional<Consulta> findByCitaId(UUID citaId) {
        return consultaRepository.findByCitaId(citaId);
    }
    public List<Consulta> findByPacienteId(UUID pacienteId) {
        return consultaRepository.findByCita_Paciente_Id(pacienteId);
    }
    public Consulta update(UUID id, Consulta consultaActualizada) {
        return consultaRepository.findById(id)
            .map(consulta -> {
                consulta.setDiagnostico(consultaActualizada.getDiagnostico());
                consulta.setMedicamentos(consultaActualizada.getMedicamentos());
                consulta.setObservaciones(consultaActualizada.getObservaciones());
                consulta.setEstatus(consultaActualizada.getEstatus());
                return consultaRepository.save(consulta);
            })
            .orElseThrow(() -> new RuntimeException("Consulta no encontrada con id: " + id));
    }
    
    public void delete(UUID id) {
        consultaRepository.deleteById(id);
    }
}
