package example.myapp

fun buildAquarium() {

    val acuario1 = Aquarium()
    acuario1.printSize()

    val acuario2 = Aquarium(30, 50, 110)
    acuario2.printSize()

    val acuario3 = Aquarium(width = 25)
    acuario3.printSize()

    val acuario4 = Aquarium(lenght = 120, width = 60, height = 70)
    acuario4.printSize()

    val acuario5 = Aquarium(29)
    acuario5.printSize()
    acuario5.volume = 110
    acuario5.printSize()


    val acuario6 = Aquarium(25, 40, 25)
    acuario6.printSize()

    val acuarioTorre1 = TowerTank(40, 25)
    acuarioTorre1.printSize()
}

fun makeFish() {

    var fish2 = Shark()
    var fish3 = Plecostosmus()

    println("Shark: ${fish2.color}")
    println("Plecostus: ${fish3.color}")

    fish2.eat()
    fish3.eat()

}

fun main() {
    makeFish()
}