package service



import model.*


class PedidoService {

    // Semana 2:
    // Arreglo con opciones base del menú.
    private val menuBase = arrayOf(
        Sushi("S01", "Sushi Roll", 5000),
        Sushi("S02", "Tempura Roll", 6500),
        Sushi("S03", "Sashimi", 7000),
        Sushi("S04", "Gohan", 4500)
    )

    // Semana 2:
    // Retorna el arreglo del menú para mostrarlo desde UI.
    fun obtenerMenu(): Array<Sushi> {
        return menuBase
    }

    // Semana 1 y 3:
    // Crea pedido validando nombre con Regex.
    fun crearPedido(cliente: String): Pedido? {
        return if (Validador.nombreValido(cliente)) {
            Pedido(cliente)
        } else {
            null
        }
    }

    // Semana 2 y 3:
    // Busca producto por código usando recorrido y validación.
    fun buscarProductoPorCodigo(codigo: String): Sushi? {
        if (!Validador.codigoValido(codigo)) {
            return null
        }

        for (producto in menuBase) {
            if (producto.codigo == codigo) {
                return producto
            }
        }
        return null
    }

    // Semana 2:
    // Agrega un producto a la lista del pedido.
    fun agregarProducto(pedido: Pedido, sushi: Sushi) {
        pedido.items.add(sushi)
    }

    // Semana 3:
    // Uso de rangos para aplicar descuento.
    fun calcularDescuento(cantidadItems: Int, total: Int): Int {
        return when (cantidadItems) {
            in 3..4 -> (total * 0.10).toInt()
            in 5..100 -> (total * 0.15).toInt()
            else -> 0
        }
    }

    // Semana 2:
    // Genera resumen del pedido.
    fun generarResumen(pedido: Pedido): String {
        val subtotal = pedido.calcularTotal()
        val descuento = calcularDescuento(pedido.items.size, subtotal)
        val totalFinal = subtotal - descuento

        //NUEVO
        val sb = StringBuilder()
        sb.appendLine("Cliente: ${pedido.cliente}")
        sb.appendLine("Productos:")

        // Semana 3:
        // Desestructuración sobre data class.
        for ((codigo, nombre, precio) in pedido.items) {
            sb.appendLine("- $codigo | $nombre | $$precio")
        }

        sb.appendLine("Cantidad de productos: ${pedido.items.size}")
        sb.appendLine("Subtotal: $$subtotal")
        sb.appendLine("Descuento: $$descuento")
        sb.appendLine("Total final: $$totalFinal")

        return sb.toString()
    }
}