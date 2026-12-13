package org.example.assignment_1

fun main(){
    print("sds")
    analyzeScores(listOf(8, 5, 1, 3))
}

fun analyzeScores(numberList: List<Int> ) {
    var sum: Double = 0.0
    for (i in numberList) {
        sum += i
    }
    val average: Double = sum/numberList.size
    println(average)
    var countBelow: Int = 0
    var countAbove: Int = 0
    var countAverage: Int = 0
    for (i in numberList) {
        if( i > average) {
            countAbove++
        } else if (i < average) {
            countBelow++
        } else {
            countAverage++
        }
    }
    println("Above average: $countAbove")
    println("Below average: $countBelow")
    println("Equal average: $countAverage")
}