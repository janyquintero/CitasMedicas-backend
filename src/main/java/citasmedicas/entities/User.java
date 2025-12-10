package citasmedicas.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.FetchType;
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @NotBlank
    @Column(unique = true, nullable = false, length = 100)
    private String username;

    @NotBlank
    @Column(nullable = false, length = 255) // Longitud 255 es estándar para hashes
    private String password;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true; // Por defecto es activo

    @ManyToOne(fetch = FetchType.EAGER, optional = false )
    @JoinColumn(name = "role_id", nullable = false)
    private Roles role;
}
