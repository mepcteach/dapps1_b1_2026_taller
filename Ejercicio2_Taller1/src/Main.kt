fun main() {

    // Entrada de datos + tipos de datos
    println("Ingrese edad:")
    val edad = readLine()?.toIntOrNull() ?: 0
   // toIntOrNull evita error si viene vacío o texto inválido

    println("Ingrese puntaje:")
    val puntaje = readLine()?.toIntOrNull() ?: 0
   // Si falla la conversión, asigna 0 por defecto

    // Uso de operadores lógicos y relacionales + expresión when
    val categoria = when {
        edad >= 18 && puntaje >= 80 -> "Usuario Premium"
        edad >= 18 && puntaje >= 50 -> "Usuario Regular"
        edad < 18 -> "Usuario menor de edad"
        else -> "Usuario sin clasificación"
    }

    // Bloque + expresión adicional
    val mensaje = if (puntaje >= 50) {
        "Buen rendimiento"
    } else {
        "Debe mejorar"
    }

    // Salida de datos
    println("Categoría: $categoria")
    println("Evaluación: $mensaje")
}