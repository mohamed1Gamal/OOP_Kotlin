package org.example.assignment_2.Q3

class Teacher(name: String, address: String) : Person(name,address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    override fun toString(): String {
        return "Teacher ${super.toString()}"
    }

    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) {
            return false
        }
        courses.add(course)
        numCourses = courses.size
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (courses.contains(course)) {
            courses.remove(course)
        } else {
            return  false
        }

        numCourses = courses.size
        return true
    }
}