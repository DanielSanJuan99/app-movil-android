package com.example.recetario

import com.example.recetario.auth.AuthRepository
import com.example.recetario.auth.LoginViewModel
import org.junit.Assert.*
import org.junit.Test
import org.mockito.kotlin.*

class LoginViewModelTest {

    private val repo = mock<AuthRepository>()
    private val viewModel = LoginViewModel(repo)

    @Test
    fun `campos_vacíos`() {
        val resultado = viewModel.login("", "")

        assertFalse(resultado.ok)
        assertEquals("Correo o contraseña vacíos", resultado.mensaje)
        verify(repo, never()).autenticar(any(), any())
    }
}