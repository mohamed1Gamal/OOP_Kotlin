package org.example.assignment_2

open class GeometricObject {
    var color: String = "white"
    var filled: Boolean = false

    constructor() {
        this.filled = false
        this.color = "white"
    }
    constructor(color: String,filled: Boolean) {
        this.color = color
        this.filled = filled
    }



    override fun toString(): String {
        return "The color of the Geometric is $color and filled"
    }

}




class Triangle : GeometricObject {
    var side1: Double = 1.0
    var side2: Double = 1.0
    var side3: Double = 1.0

    constructor() {
        this.side1 = 1.0
        this.side2 = 1.0
        this.side3 = 1.0
    }

    constructor(side1: Double,side2: Double,side3: Double) {
        this.side1 = side1
        this.side2 = side2
        this.side3 = side3
    }

    fun getArea(): Double {
        var area :Double = 0.5*side1*side2
        return area
    }

    fun getPerimeter(): Double {
        return side1+side2+side3
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}


class Rectangle : GeometricObject {
    var height: Double = 1.0
    var width: Double = 1.0

    constructor() {
        this.height= 1.0
        this.width= 1.0
    }
    constructor(color: String, filled: Boolean) : super(color, filled)

    fun getArea(): Double {
        return height * width
    }
    fun getPerimeter(): Double {
        return 2 * height * width
    }

    override fun toString(): String {
        return "Rectangle(height=$height, width=$width)"
    }

}