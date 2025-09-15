package com.example.recetario.model

class Persona (val nombre: String, var edad: Int) {
    // PROPIEDAD mutable
    var ocupacion: String = "Desconocida"

    // MÉTODO de la clase
    fun descripcion(): String {
        return "$nombre tiene $edad años y trabaja como $ocupacion"
    }
}