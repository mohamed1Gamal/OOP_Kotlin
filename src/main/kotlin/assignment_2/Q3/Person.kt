package org.example.assignment_2.Q3

open class Person {
    var name: String
    var address: String

    constructor(address: String, name: String) {
        this.address = address
        this.name = name
    }

    override fun toString(): String {
        return "$name($address)"
    }
}


