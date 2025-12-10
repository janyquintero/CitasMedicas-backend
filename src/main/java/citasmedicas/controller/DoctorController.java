package citasmedicas.controller;

import citasmedicas.dto.DoctorsResponse;
import citasmedicas.entities.Doctor;
import citasmedicas.services.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/doctores")
public class DoctorController {
    
    @Autowired
    private DoctorService doctorService;
    
    @PostMapping
    public ResponseEntity<Doctor> create(@RequestBody Doctor doctor) {
        Doctor nuevoDoctor = doctorService.save(doctor);
        return ResponseEntity.ok(nuevoDoctor);
    }
    
    @GetMapping
    public ResponseEntity<DoctorsResponse> getAll() {
        List<Doctor> doctores = doctorService.findAll();
        DoctorsResponse response = new DoctorsResponse(
            doctores.size(),
            1,
            doctores
        );
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getById(@PathVariable UUID id) {
        return doctorService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<Doctor>> getByEspecialidad(@PathVariable String especialidad) {
        List<Doctor> doctores = doctorService.findByEspecialidad(especialidad);
        return ResponseEntity.ok(doctores);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> update(@PathVariable UUID id, @RequestBody Doctor doctor) {
        try {
            Doctor doctorActualizado = doctorService.update(id, doctor);
            return ResponseEntity.ok(doctorActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        doctorService.delete(id);
        return ResponseEntity.ok().build();
    }
}
