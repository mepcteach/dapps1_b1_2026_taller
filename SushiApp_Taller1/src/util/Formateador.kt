package util


// Semana 2:
// Objeto utilitario con funciones reutilizables.
object Formateador {

    // Semana 1:
    // Función para mostrar títulos.
    fun titulo(texto: String) {
        println("\n==== $texto ====")
    }

    // Semana 1:
    // Función para mostrar dinero de forma simple.
    fun moneda(valor: Int): String {
        return "$$valor"
    }
}