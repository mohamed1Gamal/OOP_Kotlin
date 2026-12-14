package org.example.assignment_2.Q4

class Triangle(color: String, var base: Int, var height: Int) : Shape(color){

    override fun getArea(): Double {
        var area : Double = 0.5 * base * height
        return area.toDouble()
    }

    override fun toString(): String {
        return "The base is $base and the height is $height and the area of the rectangle is ${getArea()} and ${super.toString()} "
    }

}


