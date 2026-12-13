package org.example.assignment_1

fun main() {
    getDistinctNumbers(mutableListOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2))
}

fun getDistinctNumbers(listNumbers : MutableList<Int>) {
    var newArray = listNumbers.distinct()
    println("The number of distinct numbers is ${newArray.size}")

    print("ThThe distinct numbers are: ")

    for (i in newArray) {
        print( "$i " )
    }


}