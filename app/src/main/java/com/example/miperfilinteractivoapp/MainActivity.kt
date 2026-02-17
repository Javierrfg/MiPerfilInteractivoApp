package com.example.miperfilinteractivoapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.miperfilinteractivoapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Inicialización tardía del binding (lateinit)
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configuramos el View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Acción al presionar el botón
        binding.botonPerfil.setOnClickListener {
            generarPerfil()
        }
    }

    // Función personalizada para la lógica
    private fun generarPerfil() {
        // Obtenemos los textos de los campos usando val (solo lectura)
        val nombre = binding.editNombre.text.toString().trim()
        val edadTexto = binding.editEdad.text.toString().trim()

        // Validación de campos vacíos
        if (nombre.isEmpty() || edadTexto.isEmpty()) {
            binding.textResultado.text = "Por favor, completar todos los campos!"
            return
        }

        // Conversión segura de texto a número
        val edad = edadTexto.toIntOrNull() //

        // Validamos que la edad sea un número válido y mayor a 0
        if (edad == null || edad <= 0) {
            binding.textResultado.text = "X Edad no válida"
            return
        }

        // Condicional when para saber qué profesión eligió
        val profesion = when (binding.radioGrupoProfesion.checkedRadioButtonId) {
            R.id.radioEstudiante -> "Estudiante"
            R.id.radioDesarrollador -> "Desarrollador/a"
            R.id.radioProfesor -> "Profesor/a"
            else -> "Sin especificar"
        }

        // Condicional when para el mensaje final según rangos de edad
        val mensaje = when {
            edad < 18 -> "¡Hola $nombre! Eres un/a joven $profesion"
            edad in 18..25 -> "¡Hola $nombre! Un/a $profesion en plena formación"
            edad in 26..40 -> "¡Hola $nombre! Profesional activo/a como $profesion"
            else -> "¡Hola $nombre! Con experiencia como $profesion"
        }

        // Mostramos el resultado en la interfaz
        binding.textResultado.text = mensaje
    }
}