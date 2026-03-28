
// Semana 3:
// Uso de Regex para validar nombre de cliente y código.
object Validador {

    // Solo letras y espacios, mínimo 3 caracteres.
    private val regexNombre = Regex("^[A-Za-zÁÉÍÓÚáéíóúÑñ ]{3,}$")

    // Formato simple: S01, S02, S03...
    private val regexCodigo = Regex("^S[0-9]{2}$")

    fun nombreValido(nombre: String): Boolean {
        return regexNombre.matches(nombre)
    }

    fun codigoValido(codigo: String): Boolean {
        return regexCodigo.matches(codigo)
    }
}