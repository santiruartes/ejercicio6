package programacionIV.ejercicio6.controller;

import programacionIV.ejercicio6.dto.AuthResponseDTO;
import programacionIV.ejercicio6.dto.LoginRequestDTO;
import programacionIV.ejercicio6.dto.RegisterRequestDTO;

import programacionIV.ejercicio6.model.Usuario;
import programacionIV.ejercicio6.security.JwtUtils;
import programacionIV.ejercicio6.service.AuthService;
import programacionIV.ejercicio6.store.UsuarioStore;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    @Autowired
    private UsuarioStore usuarioStore;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtils jwtUtils;
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequestDTO request) {
        if (usuarioStore.existeUsername(request.getUsername())) {
            return ResponseEntity.status(409).body("El username ya está en uso");
        }
        if (usuarioStore.existeEmail(request.getEmail())) {
            return ResponseEntity.status(409).body("El email ya está registrado");
        }

        authService.registrar(request);

        return ResponseEntity.status(201).body("Usuario registrado correctamente");
}

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername
                    (), request.getPassword())
    );

        Usuario usuario = (Usuario) auth.getPrincipal();

        List<String> roles = new ArrayList<>();
        for (GrantedAuthority authority : usuario.getAuthorities()) {
            roles.add(authority.getAuthority());
        }

        String token = jwtUtils.generarToken(usuario.getUsername(), roles);
        AuthResponseDTO response = new AuthResponseDTO(token, 3600, usuario
                .getUsername());
        return ResponseEntity.ok(response);
    }
}