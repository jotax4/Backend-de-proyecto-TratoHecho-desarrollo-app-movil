package com.example.demo.controller

import com.example.demo.model.Usuario
import com.example.demo.repository.UsuarioRepository
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

data class LoginRequest(
    val correo: String = "",
    val contrasena: String = ""
)

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = ["*"])
class AuthController(private val repository: UsuarioRepository) {

    @PostMapping("/registro")
    fun registrar(@RequestBody usuario: Usuario): ResponseEntity<Any> {
        if (repository.existsByCorreo(usuario.correo)) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(mapOf("mensaje" to "El correo ya está registrado"))
        }
        val nuevoUsuario = repository.save(usuario)
        return ResponseEntity.ok(nuevoUsuario)
    }

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): ResponseEntity<Any> {
        val usuario = repository.findByCorreo(request.correo)
        return if (usuario != null && usuario.contrasena == request.contrasena) {
            ResponseEntity.ok(usuario)
        } else {
            ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(mapOf("mensaje" to "Correo o contraseña incorrectos"))
        }
    }
}