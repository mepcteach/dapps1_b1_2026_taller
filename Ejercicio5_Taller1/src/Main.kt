
// Anotación personalizada: agrega metadatos a la clase
@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class InfoSistema(val autor: String)

// Data class: permite desestructuración e igualdad estructural
@InfoSistema("Miguel")
data class Dispositivo(val codigo: String, val aniosUso: Int)

// Función principal
fun main() {

    // Regex: valida que el código tenga 3 letras y 2 números
    val patronCodigo = Regex("^[A-Z]{3}[0-9]{2}$")

    // Entrada de datos
    println("Ingrese código del dispositivo:")
    val codigo = readLine() ?: ""

    println("Ingrese años de uso:")
    val anios = readLine()?.toIntOrNull() ?: 0

    // Ranges: verifica si el valor está dentro de un intervalo
    val soporteValido = anios in 0..5

    // Creación del objeto
    val dispositivo1 = Dispositivo(codigo, anios)
    val dispositivo2 = Dispositivo(codigo, anios)

    // Desestructuración: separa propiedades en variables
    val (cod, uso) = dispositivo1

    // Igualdad estructural y referencial
    println("¿Formato válido?: ${patronCodigo.matches(codigo)}")
    println("¿Dentro de rango de soporte?: $soporteValido")
    println("Código desestructurado: $cod, Años: $uso")
    println("Igualdad estructural (==): ${dispositivo1 == dispositivo2}")
    println("Igualdad referencial (===): ${dispositivo1 === dispositivo2}")

    // Reflection: inspecciona anotaciones de la clase


    // Obtener todas las anotaciones
    val anotaciones = dispositivo1.javaClass.annotations

    for (a in anotaciones) {
        println("Anotación: ${a.annotationClass.simpleName}")

        // Verificar si es tu anotación y acceder a su valor
        if (a is InfoSistema) {
            println("Autor: ${a.autor}")
        }
    }

}