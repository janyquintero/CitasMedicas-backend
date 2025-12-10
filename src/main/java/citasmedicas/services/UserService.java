package citasmedicas.services;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import citasmedicas.entities.User;
import citasmedicas.repositories.UserRepository;
import java.util.List;


@Service
public class UserService implements UserDetailsService{
    private final UserRepository usuarioRepository;

    public UserService(UserRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional(readOnly = true) // Solo lectura, mejor rendimiento
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        // 1. Busca el usuario en PostgreSQL usando el Repositorio
        User usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con username: " + username));

                SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + usuario.getRole().getName().toString());


        // 3. Retorna la implementación de UserDetails de Spring Security
        return new org.springframework.security.core.userdetails.User(
            usuario.getUsername(),
            usuario.getPassword(), // La contraseña *hasheada* de la DB
            usuario.getIsActive(), // Indica si el usuario está habilitado
            true, // Cuenta no expirada
            true, // Credenciales no expiradas
            true, // Cuenta no bloqueada
            List.of(authority) // Roles y permisos
        );
    }
    
    @Transactional(readOnly = true)
    public User getUserEntityByUsername(String username) {
        return usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con username: " + username));
    }
    public void saveUser(User user) {
        usuarioRepository.save(user);
    }   
}
