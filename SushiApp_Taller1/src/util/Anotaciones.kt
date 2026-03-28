package util


// Semana 3:
// Anotación personalizada.
// No requiere dependencias extra.
@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class InfoMenu(val descripcion: String)