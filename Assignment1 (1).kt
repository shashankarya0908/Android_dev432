package com.pes.lib

fun main() {

    val data = "Hi! How are you?"

    // 1. how many vowels in the string
    var vowelCount = 0
    for (ch in data.lowercase()) {
        vowelCount += when (ch) {
            'a', 'e', 'i', 'o', 'u' -> 1
            else -> 0
        }
    }
    println("Number of vowels: $vowelCount")

    // 2. how many spaces
    var spaceCount = 0
    for (ch in data) {
        spaceCount += when (ch) {
            ' ' -> 1
            else -> 0
        }
    }
    println("Number of spaces: $spaceCount")

    // use of 'when' as an expression
    // (demonstrated above: `when` returns a value directly, which is added to the counters)
}
