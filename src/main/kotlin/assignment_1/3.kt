package org.example.assignment_1

fun main() {
     val value: Boolean = containsValue(listOf(8,5,4,2),1)
    if (value==true) print("Yes") else print("No")
}

fun containsValue(listNumber: List<Int>,value: Int): Boolean {
    for (i in listNumber) {
        if (value == i){
            return true
        }
    }
    return  false
}