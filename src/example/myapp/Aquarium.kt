package example.myapp

import kotlin.math.PI

open class Aquarium(width: Int = 20, height: Int = 40, lenght: Int = 100) {

    open var width: Int = width
    open var height: Int = height
    open var length: Int = lenght

    open var volume: Int
        get() = width * height * length / 1000
        set(value) {

            height = (value * 1000) / (width * length)
        }

    open var shape: String = "rectanlge"
    open var water: Double = 0.0
        get() = volume * 0.9


    init {
        println("Aquarium initializing")

    }

    init {
        println("Volume : $volume  l")
    }


    fun printSize() {
        println(
            "Width: $width cm " + "Lenght: $length cm " + "Height: $height cm " +
                    "\n Volume:$volume l water: $water (${water / volume * 100}% full)"
        )
    }

    constructor(numberOfFish: Int) : this() {
        val tank = numberOfFish * 2000 * 1.1
        height = (tank / (length * width)).toInt()
    }

}

class TowerTank(override var height: Int, var diameter: Int) :
    Aquarium(height = height, lenght = diameter, width = diameter) {

    override var volume: Int
        get() = (width / 2 * length / 2 * height / 1000 * PI).toInt()
        set(value) {
            height = ((value * 1000 / PI) / (width / 2 * length / 2)).toInt()
        }

    override var water: Double = volume * 0.8
    override var shape: String = "cylinder"

}

