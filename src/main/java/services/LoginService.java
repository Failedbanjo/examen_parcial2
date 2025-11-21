package services;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Optional;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
public interface LoginService {
    Optional<String> getUsername(HttpServletRequest request);
}