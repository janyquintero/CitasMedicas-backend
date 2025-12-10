
package citasmedicas.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.web.filter.OncePerRequestFilter;

import citasmedicas.services.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.lang.NonNull;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtUtils jwtUtils;

	@Autowired
	private UserService userService;

	@Override
	protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain)
			  throws ServletException, IOException {
		
		// Ignora el filtro para las rutas públicas
		String requestPath = request.getRequestURI();
		System.out.println("=== JWT Filter - Path: " + requestPath);
		
		if (requestPath.equals("/api/auth/register") || requestPath.equals("/api/auth/login")) {
			System.out.println("=== Ruta pública, saltando validación JWT");
			filterChain.doFilter(request, response);
			return;
		}
		
	String authHeader = request.getHeader("Authorization");
	
    String username = null;
    String token = null;
    
	// Si hay Authorization header y empieza con "Bearer "
	if (authHeader != null && authHeader.startsWith("Bearer ")) {
		try {
			// FIX: Angular envía header duplicado "Bearer token,Bearer token"
			// Tomar solo el primer token antes de la coma
			String tokenRaw = authHeader.substring(7);
			if (tokenRaw.contains(",")) {
				token = tokenRaw.split(",")[0];
				
			} else {
				token = tokenRaw;
			}
			
		    username = jwtUtils.getUserNameFromJwtToken(token);
		   
		} catch (Exception e) {
			System.err.println("=== Error procesando JWT: " + e.getMessage());
			e.printStackTrace();
		}
    }		// Si se extrajo un username válido, valida y setea la autenticación
		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = this.userService.loadUserByUsername(username);
            System.out.println("=== UserDetails cargado: " + userDetails.getUsername());

            if (jwtUtils.validateToken(token, userDetails)) {
                
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities() 
                );
 
                SecurityContextHolder.getContext().setAuthentication(authToken);
            } else {
                System.err.println("=== Token NO válido");
            }
        } else {
            System.err.println("=== No se pudo extraer username o ya hay autenticación");
        }

		filterChain.doFilter(request, response);
	}

}
