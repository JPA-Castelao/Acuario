package maquina.de.estado

object maquinaDeCafe {

    private var estadoActual: estados = estados.EstadoIdle

    fun elegirCafe(): String {

        println("Eliga su café")
        println("1-Solo")
        println("2-Con leche")

        val menu: Int = readLine()!!.toInt()

        val seleccion = when (menu) {
            1 -> return "Solo"
            2 -> return "Con leche"
            else -> return "No existe"
        }
        return seleccion
    }

    fun funcionar() {
        println("Estado actual: $estadoActual")

        when (estadoActual) {
            is estados.EstadoIdle -> {

                println("Maquina encendida, proceda a elegir su cafe")
                Thread.sleep(1000)
                estadoActual = estados.EstadoSeleccion
                println("Eligiendo café, espere: $estadoActual")
                var tipoCafe: String = elegirCafe()
                estadoActual = estados.PeparandoCafe(tipoCafe)
                (estadoActual as estados.PeparandoCafe).enMarcha()
                Thread.sleep(2000)
                println("Café servido, recoja: ${(estadoActual as estados.PeparandoCafe).tipoCafe}")
                estadoActual = estados.EstadoServido


            }

            is estados.EstadoSeleccion -> {
                println("Eligiendo café")
            }

            is estados.PeparandoCafe -> {
            }

            is estados.EstadoServido -> {
                println("Cafe servido : $estadoActual")
            }

            is estados.EstadoError -> {
                println((estadoActual as estados.EstadoError).mensajeError);
            }

        }
    }

//    fun funcionar() {
//        // 1. The loop allows the 'when' to re-evaluate the state
//        while (estadoActual !is estados.EstadoServido) {
//            println("--- Ciclo de la Máquina: $estadoActual ---")
//
//            when (val actual = estadoActual) {
//                is estados.EstadoIdle -> {
//                    println("Máquina encendida.")
//                    Thread.sleep(1000)
//                    // Just change the state and let the loop restart
//                    estadoActual = estados.EstadoSeleccion("Pendiente")
//                }
//
//                is estados.EstadoSeleccion -> {
//                    val seleccion = elegirCafe()
//                    // Transition to next state with the data
//                    estadoActual = estados.PeparandoCafe(seleccion)
//                }
//
//                is estados.PeparandoCafe -> {
//                    // Because of Smart Casting, 'actual' is PeparandoCafe here
//                    actual.enMarcha()
//                    Thread.sleep(2000)
//                    estadoActual = estados.EstadoServido
//                }
//
//                is estados.EstadoServido -> {
//                    println("¡Disfrute su café!")
//                }
//
//                is estados.EstadoError -> {
//                    println("Error: ${actual.mensajeError}")
//                    break
//                }
//            }
//        }
//    }

}