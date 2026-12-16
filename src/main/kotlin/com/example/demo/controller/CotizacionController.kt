package com.example.demo.controller

import com.example.demo.model.Cotizacion
import com.example.demo.repository.CotizacionRepository
import org.springframework.http.ResponseEntity
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/cotizaciones")
@CrossOrigin(origins = ["*"])
class CotizacionController(private val repository: CotizacionRepository) {

    @GetMapping
    fun listarTodas(): List<Cotizacion> = repository.findAll()

    @GetMapping("/cliente/{clienteId}")
    fun listarPorCliente(@PathVariable clienteId: Int): List<Cotizacion> =
        repository.findByClienteId(clienteId)

    @PostMapping
    fun crear(@RequestBody cotizacion: Cotizacion): Cotizacion =
        repository.save(cotizacion.copy(id = 0))

    @PutMapping("/{id}")
    fun actualizar(
        @PathVariable id: Long,
        @RequestBody datos: Cotizacion
    ): ResponseEntity<Cotizacion> {
        return repository.findById(id).map { existente ->
            existente.clienteId = datos.clienteId
            existente.descripcion = datos.descripcion
            existente.monto = datos.monto
            existente.estado = datos.estado
            ResponseEntity.ok(repository.save(existente))
        }.orElse(ResponseEntity.notFound().build())
    }

    @DeleteMapping("/{id}")
    @Transactional
    fun eliminar(@PathVariable id: Long): ResponseEntity<Void> {
        if (repository.existsById(id)) {
            repository.deleteById(id)
        }
        return ResponseEntity.noContent().build()
    }
}