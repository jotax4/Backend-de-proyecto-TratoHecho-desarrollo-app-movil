package com.example.demo.controller

import com.example.demo.model.Cliente
import com.example.demo.repository.ClienteRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = ["*"]) // Permite que tu app Android se conecte sin bloqueos CORS
class ClienteController(private val repository: ClienteRepository) {

    @GetMapping
    fun listarTodos(): List<Cliente> = repository.findAll()

    @PostMapping
    fun guardar(@RequestBody cliente: Cliente): Cliente = repository.save(cliente)

    @PutMapping("/{id}")
    fun actualizar(@PathVariable id: Long, @RequestBody cliente: Cliente): ResponseEntity<Cliente> {
        return if (repository.existsById(id)) {
            val actualizado = cliente.copy(id = id)
            ResponseEntity.ok(repository.save(actualizado))
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun eliminar(@PathVariable id: Long): ResponseEntity<Void> {
        return if (repository.existsById(id)) {
            repository.deleteById(id)
            ResponseEntity.ok().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}