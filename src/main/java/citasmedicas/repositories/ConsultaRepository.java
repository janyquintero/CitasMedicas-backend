package citasmedicas.repositories;

import citasmedicas.entities.Consulta;
import citasmedicas.entities.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, UUID> {
    Optional<Consulta> findByCita(Cita cita);
    Optional<Consulta> findByCitaId(UUID citaId);
    List<Consulta> findByCita_Paciente_Id(UUID pacienteId);
}

