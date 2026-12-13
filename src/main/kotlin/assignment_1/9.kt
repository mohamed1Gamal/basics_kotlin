package org.example.assignment_1

fun main() {
    countGeneral(listOf(1, 2, 3, 1, 3, 6))
}

fun countGeneral(listNumber: List<Int>) {

    for (i in listNumber.distinct()) {
        var generalNo: Int = i
        var count = 0
        for (j in listNumber){
            if(j == generalNo) {
                count++
            }
        }
        println("$generalNo -> $count")
    }
}