package com.pes.lib


fun getNumber(data: String): Int {
    // String.toInt()
    return try {
        data.toInt()
    } catch (e: NumberFormatException) {
        println("Invalid number format for input: \"$data\" - ${e.message}")
        -1
    }
}

fun main() {
    println(getNumber("12"))   // string with only digits -> 12
    println(getNumber("a1as")) // invalid -> handled, returns -1
}
