package example.myapp


interface FishColor {
    val color: String
}

interface FishAction {

    fun eat() {

    }
}

object GoldColor : FishColor {

    override val color = "gold"
}


//class Shark() : FishColor by GoldColor, FishAction {
//
//    override val color = "gray"
//
//    override fun eat() {
//        println("hunt and eat fish")
//    }

class PrintingFishAction(val food: String) : FishAction {
    override fun eat() {

        println(food)
    }
}


class Shark() : FishColor by GoldColor, FishAction {

    override val color = "gray"

    override fun eat() {
        println("hunt and eat fish")
    }

}

class Plecostosmus(fishColor: FishColor = GoldColor) :
    FishAction by PrintingFishAction("eat algae"),
    FishColor by fishColor {

}

