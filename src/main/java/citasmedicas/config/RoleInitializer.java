package citasmedicas.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import citasmedicas.entities.Roles;
import citasmedicas.enums.RoleList;
import citasmedicas.repositories.RoleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class RoleInitializer implements CommandLineRunner {
    
    private final RoleRepository roleRepository;
    private static final Logger log = LoggerFactory.getLogger(RoleInitializer.class);

    public RoleInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }
    @Override
    public void run(String... args) throws Exception {
        
        log.info("Iniciando la verificación y población de roles...");

        // Iteramos sobre todos los valores de nuestro enum RoleList
        for (RoleList roleEnum : RoleList.values()) {
            
            // 1. Intentamos buscar el rol por su nombre (ej. ADMIN, USER)
            if (roleRepository.findByName(roleEnum).isEmpty()) {
                
                // 2. Si el Optional está vacío, el rol no existe, lo creamos.
                Roles newRole = new Roles();
                newRole.setName(roleEnum);
                
                // 3. Guardamos el nuevo rol en la base de datos
                roleRepository.save(newRole);
                
                log.info("  -> Rol '{}' insertado correctamente.", roleEnum.name());
            } else {
                log.debug("  -> Rol '{}' ya existe.", roleEnum.name());
            }
        }
        
        log.info("Población de roles completada.");
    }
}
