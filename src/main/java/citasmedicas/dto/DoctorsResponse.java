package citasmedicas.dto;

import citasmedicas.entities.Doctor;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorsResponse {
    private int count;
    private int pages;
    private List<Doctor> doctors;
}
