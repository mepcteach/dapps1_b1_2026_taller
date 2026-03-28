package model

import util.InfoMenu


// Semana 3:
// Se utiliza una anotación personalizada para etiquetar esta clase.
@InfoMenu("Producto del menú de sushi")
data class Sushi(
    val codigo: String,
    val nombre: String,
    val precio: Int
)