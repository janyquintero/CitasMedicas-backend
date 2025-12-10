package citasmedicas.controller;

import citasmedicas.dto.PacientesResponse;
import citasmedicas.entities.Cita;

import citasmedicas.entities.Paciente;
import citasmedicas.services.CitaService;
import citasmedicas.services.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {
    
    @Autowired
    private PacienteService pacienteService;
    
    @Autowired
    private CitaService citaService;
    
    @PostMapping
    public ResponseEntity<Paciente> create(@RequestBody Paciente paciente) {
        Paciente nuevoPaciente = pacienteService.save(paciente);
        return ResponseEntity.ok(nuevoPaciente);
    }
    
    @GetMapping
    public ResponseEntity<PacientesResponse> getAll() {
        List<Paciente> pacientes = pacienteService.findAll();
        PacientesResponse response = new PacientesResponse(
            pacientes.size(),
            1,
            pacientes
        );
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Paciente> getById(@PathVariable UUID id) {
        return pacienteService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Paciente> update(@PathVariable UUID id, @RequestBody Paciente paciente) {
        try {
            Paciente pacienteActualizado = pacienteService.update(id, paciente);
            return ResponseEntity.ok(pacienteActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        pacienteService.delete(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/{id}/historial")
    public ResponseEntity<List<Cita>> getHistorial(@PathVariable UUID id) {
        List<Cita> historial = citaService.findByPacienteId(id);
        return ResponseEntity.ok(historial);
    }
}
