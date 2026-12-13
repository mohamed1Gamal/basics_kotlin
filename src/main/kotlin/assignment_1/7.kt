package org.example.assignment_1

fun main() {
    reverseArray(mutableListOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10))
}
fun reverseArray(listNumbers : MutableList<Int>) {
   var newArray: MutableList<Int> = mutableListOf<Int>();
    for(i in listNumbers.lastIndex downTo 0 ) {
//        newArray.add(i)
        print("${listNumbers[i]} ")
    }
}