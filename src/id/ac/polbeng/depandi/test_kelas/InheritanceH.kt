package id.ac.polbeng.depandi.test_kelas

open class Rectangle {
    open fun draw() {
        println("From Base Class Rectangle")
    }
}

interface Polygon {
    fun draw() {
        println("From interface Polygon")
    }
}

class Square : Rectangle(), Polygon {
    override fun draw() {
        super<Rectangle>.draw()   // panggil dari class
        super<Polygon>.draw()     // panggil dari interface
        println("From class Square")
    }
}

fun main() {
    val square = Square()
    square.draw()
}