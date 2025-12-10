package citasmedicas.services;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;

import citasmedicas.controller.AuthResponse;
import citasmedicas.controller.LoginRequest;
import citasmedicas.controller.RegisterRequest;
import citasmedicas.jwt.JwtUtils;
import citasmedicas.repositories.RoleRepository;
import citasmedicas.repositories.UserRepository;
import citasmedicas.entities.User;
import citasmedicas.entities.Roles;
import citasmedicas.enums.RoleList;

@Service
public class AuthService {

    private final UserService userService;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;

    // Inyección de dependencias de todos los componentes de seguridad
    public AuthService(UserService userService, RoleRepository roleRepository, PasswordEncoder passwordEncoder,
                       UserRepository userRepository, JwtUtils jwtUtils, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
    }
    
    public AuthResponse authenticate(LoginRequest request) {
        try {
            // 1. Crear el token de autenticación no autenticado
            Authentication authenticationToken = new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            );
            
            // 2. Autenticar: Delega la verificación al AuthenticationManager
            Authentication authentication = authenticationManager.authenticate(authenticationToken);

            // 3. Establecer el usuario autenticado en el contexto
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // 4. Generar el Token JWT
            String jwt = jwtUtils.generateJwtToken(authentication);

            // 5. Obtener la entidad User y devolverla junto al token
            String username = request.getUsername();
            User userEntity = userService.getUserEntityByUsername(username);
            return new AuthResponse(userEntity, jwt);
        } catch (Exception e) {
            System.err.println("Error en authenticate: " + e.getClass().getName() + " - " + e.getMessage());
            e.printStackTrace();
            
            // Si falla la autenticación o generación de JWT, devolver con token vacío
            User userEntity = userService.getUserEntityByUsername(request.getUsername());
            return new AuthResponse(userEntity, "");
        }
    } 
      
    public AuthResponse register(RegisterRequest request) {
        // Crear nueva entidad User
        User nuevoUsuario = new User();
        nuevoUsuario.setUsername(request.getUsername());

        // Hashear la contraseña
        String hashedPassword = passwordEncoder.encode(request.getPassword());
        nuevoUsuario.setPassword(hashedPassword);
        
        // Asignar rol USER por defecto
        Roles userRole = roleRepository.findByName(RoleList.USER)
        .orElseThrow(() -> new RuntimeException("Rol USER no encontrado"));
        nuevoUsuario.setRole(userRole);
        // Marcar como activo
        nuevoUsuario.setIsActive(true);
        
        // Guardar en la base de datos
        userRepository.save(nuevoUsuario);

        // Auto-login: Autenticar al usuario recién registrado y generar JWT
        try {
            Authentication authenticationToken = new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            );
            Authentication authentication = authenticationManager.authenticate(authenticationToken);
            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtUtils.generateJwtToken(authentication);
            return new AuthResponse(nuevoUsuario, jwt);
        } catch (Exception e) {
            System.err.println("Error generando JWT en registro: " + e.getMessage());
            e.printStackTrace();
            // Si falla, devolver sin token
            return new AuthResponse(nuevoUsuario, "");
        }
    }   
}
