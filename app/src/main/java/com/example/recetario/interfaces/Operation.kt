package com.example.recetario.interfaces

interface Operacion {
    fun ejecutar(a: Int, b: Int): Int
}

class Suma: Operacion {
    override fun ejecutar(a: Int, b: Int): Int = a + b
}