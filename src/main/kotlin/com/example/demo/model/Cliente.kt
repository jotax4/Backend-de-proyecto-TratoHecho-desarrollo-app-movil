package com.example.demo.model

import jakarta.persistence.*

@Entity
@Table(name = "clientes")
data class Cliente(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    var rut: String = "",
    var nombre: String = "",
    var empresa: String = "",
    var correo: String = "",
    var telefono: String = ""
)