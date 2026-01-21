package maquina.de.estado

sealed class estados {

    object EstadoIdle : estados()

    object EstadoServido : estados()

    data object EstadoSeleccion : estados() {

    }

    data class EstadoError(val mensajeError: String) : estados()
    data class PeparandoCafe(val tipoCafe: String) : estados() {
        fun enMarcha() {
            println("Marchando un $tipoCafe")
        }
    }

}