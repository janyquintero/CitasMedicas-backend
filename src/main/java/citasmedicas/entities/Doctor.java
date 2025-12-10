package citasmedicas.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "doctores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private UUID id;
    
    @Column(nullable = false)
    private String nombre;
    
    @Column(nullable = false)
    private String especialidad;
    
    @Column(nullable = false, unique = true)
    private String cedula;
    
    @Column(nullable = false)
    private String telefono;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String estatus = "activo"; // activo, inactivo
}
