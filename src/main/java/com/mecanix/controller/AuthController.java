package com.mecanix.controller;

import com.mecanix.dto.AuthResponse;
import com.mecanix.dto.LoginRequest;
import com.mecanix.exception.CredencialesInvalidasException;
import com.mecanix.model.Rol;
import com.mecanix.model.Usuario;
import com.mecanix.repository.RolRepository;
import com.mecanix.repository.UsuarioRepository;
import com.mecanix.security.JwtService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UsuarioRepository usuarioRepository,
                          RolRepository rolRepository,
                          PasswordEncoder passwordEncoder,
                          JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(request.email())
                .orElseThrow(() -> new CredencialesInvalidasException("Correo o contraseña incorrectos."));

        if (!Boolean.TRUE.equals(usuario.getActivo())) {
            throw new CredencialesInvalidasException(
                    "Tu cuenta está pendiente de aprobación por uno de los administradores."
            );
        }

        if (!passwordEncoder.matches(request.password(), usuario.getPasswordHash())) {
            throw new CredencialesInvalidasException("Correo o contraseña incorrectos.");
        }

        String token = jwtService.generarToken(usuario);
        String rolNombre = usuario.getRol() != null ? usuario.getRol().getNombre() : "CLIENTE";
        var userInfo = new AuthResponse.UserInfo(
                usuario.getIdUsuario(),
                usuario.getNombreCompleto(),
                usuario.getEmail(),
                rolNombre,
                usuario.obtenerPermisos()
        );

        return ResponseEntity.ok(new AuthResponse(token, userInfo));
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrarCuenta(@RequestBody Map<String, String> body) {
        String nombre = body.getOrDefault("nombre", "").trim();
        String email = body.getOrDefault("email", "").trim().toLowerCase();
        String password = body.getOrDefault("password", "");
        String rolSolicitado = body.getOrDefault("rol", "CLIENTE").trim().toUpperCase();

        if (nombre.isBlank() || email.isBlank() || password.length() < 6) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Completa tu nombre, correo válido y una contraseña de al menos 6 caracteres."));
        }

        if (usuarioRepository.findByEmail(email).isPresent()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Ya existe una cuenta registrada con ese correo electrónico."));
        }

        if ("ADMIN".equals(rolSolicitado)) {
            rolSolicitado = "CLIENTE";
        }

        Rol rol = rolRepository.findByNombre(rolSolicitado)
                .orElseGet(() -> rolRepository.findByNombre("CLIENTE")
                        .orElseThrow(() -> new RuntimeException("Rol no disponible.")));

        Usuario nuevo = new Usuario();
        nuevo.setNombreCompleto(nombre);
        nuevo.setEmail(email);
        nuevo.setPasswordHash(passwordEncoder.encode(password));
        nuevo.setActivo(false);
        nuevo.setRol(rol);
        usuarioRepository.save(nuevo);

        return ResponseEntity.ok(Map.of(
                "mensaje", "Solicitud enviada. Tu cuenta debe ser aprobada por uno de los dos administradores antes de iniciar sesión."
        ));
    }
}