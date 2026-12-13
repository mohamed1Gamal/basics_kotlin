package org.example.assignment_1

fun main() {
    assignGrades(listOf(40, 55, 70, 58))
}

fun assignGrades(listNumber: List<Int>) {
    var bestScore: Int = listNumber.max()
    for (i in listNumber) {
        if( i >= bestScore-10) {
            println("Student ${listNumber.indexOf(i)+1} score is ${i} and grade is A")
        } else if( i >= bestScore-20) {
            println("Student ${listNumber.indexOf(i)+1} score is ${i} and grade is B")
        } else if( i >= bestScore-30) {
            println("Student ${listNumber.indexOf(i)+1} score is ${i} and grade is C")
        }else if( i >= bestScore-40) {
            println("Student ${listNumber.indexOf(i)+1} score is ${i} and grade is D")
        } else {
            println("Student ${listNumber.indexOf(i)+1} score is ${i} and grade is D")
        }
    }
}
