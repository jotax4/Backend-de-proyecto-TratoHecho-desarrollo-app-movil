package com.example.demo.model

import jakarta.persistence.*

@Entity
@Table(name = "usuarios")
data class Usuario(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    var nombre: String = "",
    @Column(unique = true)
    var correo: String = "",
    var contrasena: String = ""
)