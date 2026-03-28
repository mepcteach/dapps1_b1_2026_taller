fun main() {

    // Entrada de datos (I/O) + variables + tipos de datos
    println("Ingrese su nombre:")
    val nombre = readLine() ?: ""  // String

    println("Ingrese el monto de compra:")
    val monto = readLine()?.toDoubleOrNull() ?: 200.0

    // Variable mutable
    var descuento = 0.0

    // Uso de operadores + expresión if (retorna valor)
    descuento = if (monto > 50000) {
        monto * 0.10   // Operador aritmético
    } else {
        0.0
    }

    // Bloque de código + operadores
    val total = monto - descuento

    // Salida de datos + interpolación
    println("Cliente: $nombre")
    println("Descuento aplicado: $descuento")
    println("Total a pagar: $total")
}