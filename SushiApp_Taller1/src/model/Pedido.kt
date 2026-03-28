
package model

// Semana 2:
// Clase que representa un pedido con lista de productos.
data class Pedido(
    val cliente: String,
    val items: MutableList<Sushi> = mutableListOf()
) {
    // Semana 2:
    // Función que calcula el total recorriendo la colección.
    fun calcularTotal(): Int {
        var total = 0
        for (item in items) {
            total += item.precio
        }
        return total
    }
}