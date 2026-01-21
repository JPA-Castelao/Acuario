package example.myapp.decor

data class Decoration(val rocks: String) {


    fun makeDecorations() {
        val deco1 = Decoration("granite")
        println(deco1)
    }


    fun main() {
        makeDecorations()
    }
}