package org.example.assignment_1

fun main() {
    //Write a function getMin that takes an array ( IntArray ) as a parameter for the function and
// returns the minimum value of the array.
    intArray(listOf(9,3,6,4,8))
}

fun intArray(listNumber: List<Int>) {
    var min: Int = listNumber[0]
    for ( i in listNumber) {
        if (i < min) {
            min = i
        }
    }
    println(min)
}