package com.example.perfilestudiante.ui.viewModel


import androidx.lifecycle.ViewModel
import com.example.perfilestudiante.R
import com.example.perfilestudiante.data.Model.Perfil
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PerfilViewModel : ViewModel() {

    private val _perfil = MutableStateFlow(
        Perfil(
            nombre = "Juan Sebastian Rodriguez Blanco",
            programa = "Ingenieria de sistemas y computacion ",
            semestre = "5° Semestre",
            descripcion = "Estudiante apasionado por el desarrollo móvil.",
            edad = 18,
            ciudad = "Zipaquira",
            correo = "sjrodriguez@ucundinamarca.edu.co",
            hobbies = listOf("Programar", "Escuchar música", "Leer"),
            pasatiempos = listOf("Ver series", "Jugar videojuegos", "Cocinar"),
            deportes = listOf("Fútbol", "Ciclismo", "Natación"),
            intereses = listOf("Inteligencia Artificial", "Apps móviles", "Videojuegos"),
            imagenUrl = "https://www.shutterstock.com/image-vector/avatar-gender-neutral-silhouette-vector-600nw-2470054311.jpg"
        )
    )
    val perfil: StateFlow<Perfil> = _perfil

    // Estado para mostrar/ocultar secciones
    private val _seccionVisible = MutableStateFlow("hobbies")
    val seccionVisible: StateFlow<String> = _seccionVisible

    fun cambiarSeccion(seccion: String) {
        _seccionVisible.value = if (_seccionVisible.value == seccion) "" else seccion
    }
}