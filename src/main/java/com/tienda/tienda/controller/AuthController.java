package com.tienda.tienda.controller;

import com.tienda.tienda.entity.Usuario;
import com.tienda.tienda.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Usuario user) {
        Optional<Usuario> u = usuarioRepository.findByUsername(user.getUsername());

        if (u.isPresent() && passwordEncoder.matches(user.getPassword(), u.get().getPassword())) {
            return ResponseEntity.ok("Login exitoso");
        } else {
            return ResponseEntity.status(401).body("Credenciales incorrectas " + user.getPassword() + " " + u.get().getPassword());
        }
    }

    @GetMapping("/crear-admin")
    public String crearAdmin() {
        // Si ya existe el usuario admin, lo buscamos o creamos uno nuevo
        Usuario u = usuarioRepository.findByUsername("admin").orElse(new Usuario());
        u.setUsername("admin");
        u.setPassword(passwordEncoder.encode("1234")); // Cifra '1234' correctamente
        usuarioRepository.save(u);
        
        return "¡Usuario admin actualizado con éxito con la clave 1234! Hash generado: " + u.getPassword();
    }
}