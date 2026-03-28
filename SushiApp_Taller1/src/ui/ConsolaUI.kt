package ui

import model.Pedido
import service.PedidoService
import util.Formateador


class ConsolaUI {

    // Semana 2:
    // Se delega la lógica al servicio.
    private val service = PedidoService()

    fun iniciar() {
        Formateador.titulo("Sistema de Pedido de Sushi")

        // Semana 1:
        // Entrada de datos con null safety.
        print("Ingrese nombre del cliente: ")
        val nombreCliente = readLine()?.trim() ?: ""

        val pedido = service.crearPedido(nombreCliente)

        // Semana 1 y 3:
        // Validación con if como expresión.
        if (pedido == null) {
            println("Nombre inválido. Debe contener solo letras y al menos 3 caracteres.")
            return
        }

        menuPrincipal(pedido)
    }

    private fun menuPrincipal(pedido: Pedido) {
        var salir = false

        while (!salir) {
            Formateador.titulo("Menú Principal")
            println("1. Ver menú de sushi")
            println("2. Agregar producto al pedido")
            println("3. Ver resumen del pedido")
            println("4. Salir")
            print("Seleccione una opción: ")

            // Semana 1:
            // Conversión segura con toIntOrNull.
            val opcion = readLine()?.toIntOrNull() ?: 0

            // Semana 1 y 2:
            // when para controlar flujo.
            when (opcion) {
                1 -> mostrarMenu()
                2 -> agregarProductoAlPedido(pedido)
                3 -> mostrarResumen(pedido)
                4 -> {
                    println("Gracias por usar el sistema.")
                    salir = true
                }
                else -> println("Opción no válida.")
            }
        }
    }

    private fun mostrarMenu() {
        Formateador.titulo("Carta de Sushi")

        val menu = service.obtenerMenu()

        // Semana 2:
        // Recorrido de arreglo.
        for (item in menu) {
            println("${item.codigo} - ${item.nombre} - ${Formateador.moneda(item.precio)}")
        }
    }

    private fun agregarProductoAlPedido(pedido: Pedido) {
        mostrarMenu()
        print("Ingrese código del producto: ")
        val codigo = readLine()?.trim()?.uppercase() ?: ""

        try {
            // Semana 2:
            // Manejo de errores con try-catch.
            val producto = service.buscarProductoPorCodigo(codigo)

            if (producto != null) {
                service.agregarProducto(pedido, producto)
                println("Producto agregado correctamente.")
            } else {
                println("Código inválido o producto no encontrado.")
            }
        } catch (e: Exception) {
            println("Ocurrió un error al agregar el producto: ${e.message}")
        } finally {
            // Semana 2:
            // finally se ejecuta siempre.
            println("Operación de agregado finalizada.")
        }
    }

    private fun mostrarResumen(pedido: Pedido) {
        Formateador.titulo("Resumen del Pedido")

        if (pedido.items.isEmpty()) {
            println("Aún no hay productos en el pedido.")
            return
        }

        println(service.generarResumen(pedido))
    }
}