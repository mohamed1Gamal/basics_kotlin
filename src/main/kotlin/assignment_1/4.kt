package org.example.assignment_1

fun main() {
    calculateEven(listOf(8,5,4,2))
}

fun calculateEven(listNumber: List<Int>) {
    var sum: Int = 0
    for (i in listNumber) {
        if (i%2 == 0) {
            sum+=i
        }
    }
    print(sum)
}