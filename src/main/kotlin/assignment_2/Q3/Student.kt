package org.example.assignment_2.Q3

class Student(name: String, address: String) : Person(name,address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf();
    val grades: MutableList<Int> = mutableListOf();

    override fun toString(): String {
        return "Student ${super.toString()}"
    }

    fun addCourseGrade(course: String, grade: Int)  {
        this.courses.add(course)
        this.grades.add(grade)
    }
    fun printGrades() {
        for (i in courses) {
            for (j in grades) {
                if (courses.indexOf(i) == grades.indexOf(j)) {
                    println("The grade of $i is $j")
                }
            }
        }
    }
    fun getAverageGrades(): Double{
        return (grades.average())
    }
}
