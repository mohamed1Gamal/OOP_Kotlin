package org.example.assignment_2.Q4

abstract class Shape( var color: String) {
    abstract fun getArea(): Double
    override fun toString(): String {
        return "The color is $color"
    }
}