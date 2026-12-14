package org.example.assignment_2.Q4


class Rectangle(color: String, var length: Int, var width: Int) : Shape(color) {

    override fun getArea(): Double {
        var area : Int = length * width
        return area.toDouble()
    }

    override fun toString(): String {
        return "The length is $length and the width is $width and the area of the rectangle is ${getArea()} and ${super.toString()} "
    }

}