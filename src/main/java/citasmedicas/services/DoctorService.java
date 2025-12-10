package citasmedicas.services;

import citasmedicas.entities.Doctor;
import citasmedicas.repositories.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DoctorService {
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    public Doctor save(Doctor doctor) {
        return doctorRepository.save(doctor);
    }
    
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }
    
    public Optional<Doctor> findById(UUID id) {
        return doctorRepository.findById(id);
    }
    
    public Doctor update(UUID id, Doctor doctorActualizado) {
        return doctorRepository.findById(id)
            .map(doctor -> {
                doctor.setNombre(doctorActualizado.getNombre());
                doctor.setEspecialidad(doctorActualizado.getEspecialidad());
                doctor.setCedula(doctorActualizado.getCedula());
                doctor.setTelefono(doctorActualizado.getTelefono());
                doctor.setEmail(doctorActualizado.getEmail());
                doctor.setEstatus(doctorActualizado.getEstatus());
                return doctorRepository.save(doctor);
            })
            .orElseThrow(() -> new RuntimeException("Doctor no encontrado con id: " + id));
    }
    
    public void delete(UUID id) {
        doctorRepository.deleteById(id);
    }
    
    public List<Doctor> findByEspecialidad(String especialidad) {
        return doctorRepository.findByEspecialidad(especialidad);
    }
}
