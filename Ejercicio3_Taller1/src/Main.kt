fun mostrarProductos(productos: MutableList<String>) {
    // Función + colección List + recorrido for
    println("Productos registrados:")
    for (producto in productos) {
        println("- $producto") // String e interpolación
    }
}

fun main() {
    // Arreglo + string
    val categorias = arrayOf("Aseo", "Alimentos", "Bebidas")
    println("Categorías disponibles: ${categorias.joinToString()}")

    // Colección mutable
    val productos = mutableListOf<String>()

    // Entrada de datos + null safety
    println("Ingrese un producto:")
    val nombreProducto = readLine()
        ?.trim()
        ?.takeIf { it.isNotBlank() }
        ?: "Producto sin nombre"

    // Flujo de control if
    if (nombreProducto.isNotEmpty()) {
        productos.add(nombreProducto)
    }

    // Función
    mostrarProductos(productos)

    // POO: creación de objeto
    val item = Producto(nombreProducto, 1500.0)
    item.mostrarInfo()
}

// POO: clase con propiedades y método
class Producto(val nombre: String, val precio: Double) {
    fun mostrarInfo() {
        println("Producto: $nombre - Precio: $precio")
    }
}