package citasmedicas.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import citasmedicas.entities.Roles;
import citasmedicas.enums.RoleList;

@Repository
public interface RoleRepository extends JpaRepository<Roles, Integer> {

	Optional<Roles> findByName(RoleList name);

}
