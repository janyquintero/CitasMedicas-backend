package citasmedicas.dto;

import citasmedicas.entities.Paciente;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PacientesResponse {
    private int count;
    private int pages;
    private List<Paciente> pacientes;
}
