
package citasmedicas.example.citas_medias_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication(scanBasePackages = {"citasmedicas"})
@EnableJpaRepositories(basePackages = "citasmedicas.repositories")
@EntityScan(basePackages = "citasmedicas.entities")
public class CitasMediasBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(CitasMediasBackendApplication.class, args);
	}

}
