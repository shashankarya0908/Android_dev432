package com.pes.lib

// functional programming, collections
fun main() {

    val phoneNumbers = listOf<String>("1234567890", "123", "", "0987654321")

    // 1. using lambda, filter valid phone numbers - 10 digits
    val validNumbers = phoneNumbers.filter { it.length == 10 && it.all { ch -> ch.isDigit() } }
    println("Valid phone numbers: $validNumbers")

    // 2. using lambda, print all phone numbers, if invalid - print 'NAN'
    phoneNumbers.map { number ->
        if (number.length == 10 && number.all { ch -> ch.isDigit() }) number else "NAN"
    }.forEach { println(it) }
}
