package com.example.demo.model

import jakarta.persistence.*

@Entity
@Table(name = "cotizaciones")
data class Cotizacion(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    var clienteId: Int = 0,
    var descripcion: String = "",
    var monto: Double = 0.0,
    var estado: String = "Pendiente"
)