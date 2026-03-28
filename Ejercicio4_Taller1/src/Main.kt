fun evaluarStock(stock: Int): String {
    // Función + when como flujo de control
    return when {
        stock > 10 -> "Stock suficiente"
        stock in 1..10 -> "Stock bajo"
        else -> "Sin stock"
    }
}
fun main() {
    // String nullable + null safety
    println("Ingrese nombre del producto:")
    val nombre: String? = readLine()

    println("Ingrese cantidad de stock:")
    val entradaStock = readLine()

    try {
        // Conversión + manejo de errores
        val stock = entradaStock?.toInt() ?: 0

        // Uso de función
        val mensaje = evaluarStock(stock)

        // Colección Map
        val productoInfo = mapOf(
            "nombre" to (nombre ?: "Sin nombre"),
            "estado" to mensaje
        )

        // Salida de datos + recorrido
        for ((dato, valor) in productoInfo) {
            println("$dato: $valor")
        }

    } catch (e: NumberFormatException) {
        // Catch para error de conversión
        println("Error: debe ingresar un número válido.")
    } finally {
        // Finally siempre se ejecuta
        println("Proceso de validación finalizado.")
    }
}