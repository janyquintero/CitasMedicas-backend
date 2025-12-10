   
package citasmedicas.controller;

import citasmedicas.entities.Consulta;
import citasmedicas.services.ConsultaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {
    
    @Autowired
    private ConsultaService consultaService;
    
    @PostMapping
    public ResponseEntity<Consulta> create(@RequestBody Consulta consulta) {
        Consulta nuevaConsulta = consultaService.save(consulta);
        return ResponseEntity.ok(nuevaConsulta);
    }
 @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<Consulta>> getByPacienteId(@PathVariable UUID pacienteId) {
        List<Consulta> consultas = consultaService.findByPacienteId(pacienteId);
        return ResponseEntity.ok(consultas);
    }
    @GetMapping
    public ResponseEntity<?> getAll(@RequestParam(value = "page", required = false, defaultValue = "1") int page,
                                    @RequestParam(value = "size", required = false, defaultValue = "10") int size) {
        List<Consulta> allConsultas = consultaService.findAll();
        int total = allConsultas.size();
        int pages = (int) Math.ceil((double) total / size);
        int fromIndex = Math.max(0, (page - 1) * size);
        int toIndex = Math.min(fromIndex + size, total);
        List<Consulta> consultas = allConsultas.subList(fromIndex, toIndex);
        return ResponseEntity.ok(new citasmedicas.dto.ConsultasResponse(total, pages, consultas));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Consulta> getById(@PathVariable UUID id) {
        return consultaService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/cita/{citaId}")
    public ResponseEntity<Consulta> getByCitaId(@PathVariable UUID citaId) {
        return consultaService.findByCitaId(citaId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Consulta> update(@PathVariable UUID id, @RequestBody Consulta consulta) {
        try {
            Consulta consultaActualizada = consultaService.update(id, consulta);
            return ResponseEntity.ok(consultaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        consultaService.delete(id);
        return ResponseEntity.ok().build();
    }
}
