package citasmedicas.dtos;

import citasmedicas.entities.Roles;

public class UserResponseDto {
    String id;
    String username; 
    String password;
    Roles role;
    boolean isActive;
}
