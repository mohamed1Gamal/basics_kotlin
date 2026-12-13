package org.example.assignment_1

fun main() {
    selectionSort(mutableListOf(1, 0, 3, 6, 2, 5))
}

fun selectionSort(listNumber: MutableList<Int>) {
    var newArray: MutableList<Int> = mutableListOf()
    for (i in listNumber) {
        var intial = i
        for (j in listNumber) {
            if(j< intial) {
                newArray.add(j)
            }
        }
    }
        print(newArray)
}