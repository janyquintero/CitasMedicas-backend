package citasmedicas.controller;

import citasmedicas.entities.User;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class AuthResponse {
  public User user;
  public String token; 
}
