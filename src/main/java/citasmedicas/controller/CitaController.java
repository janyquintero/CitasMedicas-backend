package citasmedicas.controller;

import citasmedicas.entities.Cita;
import citasmedicas.entities.Paciente;
import citasmedicas.entities.Doctor;
import citasmedicas.dto.CitaRequest;
import citasmedicas.services.CitaService;
import citasmedicas.services.PacienteService;
import citasmedicas.services.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/citas")
public class CitaController {
    @Autowired
    private CitaService citaService;
    @Autowired
    private PacienteService pacienteService;
    @Autowired
    private DoctorService doctorService;
    
    @PostMapping
    public ResponseEntity<?> create(@RequestBody CitaRequest citaRequest) {
        try {
            System.out.println("Recibida citaRequest: " + citaRequest);
            Paciente paciente = pacienteService.findById(citaRequest.getPacienteId())
                    .orElse(null);
            Doctor doctor = doctorService.findById(citaRequest.getDoctorId())
                    .orElse(null);
            if (paciente == null || doctor == null) {
                return ResponseEntity.badRequest().body("Paciente o Doctor no encontrado");
            }
            Cita cita = new Cita();
            cita.setPaciente(paciente);
            cita.setDoctor(doctor);
            cita.setFechaHora(citaRequest.getFechaHora());
            cita.setMotivo(citaRequest.getMotivo());
            cita.setEstado(Cita.EstadoCita.valueOf(citaRequest.getEstado()));
            cita.setObservaciones(citaRequest.getObservaciones());
            Cita nuevaCita = citaService.save(cita);
            System.out.println("Cita grabada: " + nuevaCita);
            return ResponseEntity.ok(nuevaCita);
        } catch (Exception e) {
            System.out.println("Error al grabar cita: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error al grabar cita: " + e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<?> getAll(@RequestParam(value = "page", required = false, defaultValue = "1") int page,
                                    @RequestParam(value = "size", required = false, defaultValue = "10") int size) {
        List<Cita> allCitas = citaService.findAll();
        int total = allCitas.size();
        int pages = (int) Math.ceil((double) total / size);
        int fromIndex = Math.max(0, (page - 1) * size);
        int toIndex = Math.min(fromIndex + size, total);
        List<Cita> citas = allCitas.subList(fromIndex, toIndex);
        return ResponseEntity.ok(new citasmedicas.dto.CitasResponse(total, pages, citas));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Cita> getById(@PathVariable UUID id) {
        return citaService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<Cita>> getByPaciente(@PathVariable UUID pacienteId) {
        List<Cita> citas = citaService.findByPacienteId(pacienteId);
        return ResponseEntity.ok(citas);
    }
    
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Cita>> getByDoctor(@PathVariable UUID doctorId) {
        List<Cita> citas = citaService.findByDoctorId(doctorId);
        return ResponseEntity.ok(citas);
    }
    
    @GetMapping("/fecha")
    public ResponseEntity<List<Cita>> getByFechaRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {
        List<Cita> citas = citaService.findByFechaRange(inicio, fin);
        return ResponseEntity.ok(citas);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Cita> update(@PathVariable UUID id, @RequestBody Cita cita) {
        try {
            Cita citaActualizada = citaService.update(id, cita);
            return ResponseEntity.ok(citaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        citaService.delete(id);
        return ResponseEntity.ok().build();
    }
}
