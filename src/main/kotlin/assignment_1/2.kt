package org.example.assignment_1

fun main() {
    getSecondSmallest(mutableListOf(9,3,6,4,8))
}

fun getSecondSmallest(listNumber: MutableList<Int>) {
    var min: Int = listNumber[0]
    for ( i in listNumber) {
        if (i < min) {
            min = i
        }
    }
    listNumber.remove(min)
    var secMin: Int = listNumber[0]
    for ( i in listNumber) {
        if (i < secMin) {
            secMin = i
        }
    }
    println(secMin)
}