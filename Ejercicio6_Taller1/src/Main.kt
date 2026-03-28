// Data class: permite igualdad estructural y desestructuración
data class Servicio(val nombre: String, val costo: Double) {
    // Sobrecarga de operadores: suma costos de dos servicios
    operator fun plus(otro: Servicio): Servicio {
        return Servicio("$nombre + ${otro.nombre}", costo + otro.costo)
    }
    // Sobrecarga de operadores: comparación por costo
    operator fun compareTo(otro: Servicio): Int {
        return this.costo.compareTo(otro.costo)
    }
}
fun main() {

    // Creación de objetos
    val servicio1 = Servicio("Pantalla", 50000.0)
    val servicio2 = Servicio("Batería", 30000.0)

    // Sobrecarga de operador +
    val servicioTotal = servicio1 + servicio2

    // Desestructuración del objeto
    val (nombreServicio, costoServicio) = servicioTotal

    // Salida de datos
    println("Servicio combinado: $nombreServicio")
    println("Costo total: $costoServicio")

    // Comparación de objetos con operadores e igualdad estructural
    println("¿Servicio 1 cuesta más que servicio 2?: ${servicio1 > servicio2}")
    println("¿Son iguales en contenido?: ${servicio1 == servicio2}")

    // Reflection: listar miembros de la clase
    println("Miembros de la clase Servicio:")
    println("Clase: ${Servicio::class.simpleName}")

    // Map con desestructuración
    val tecnicos = mapOf("Ana" to "Senior", "Luis" to "Junior")
    for ((nombre, nivel) in tecnicos) {
        println("Técnico: $nombre - Nivel: $nivel")
    }
}