package com.example.demo.repository

import com.example.demo.model.Cotizacion
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CotizacionRepository : JpaRepository<Cotizacion, Long> {
    fun findByClienteId(clienteId: Int): List<Cotizacion>
}