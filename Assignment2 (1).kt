package com.pes.lib

fun convert(names: Array<String?>) {

    // convert the names in array into uppercase -
    // demonstrating explicit null check, safe call operator,
    // elvis operator, and assertion operator

    for (name in names) {

        // 1. explicit null check
        if (name != null) {
            println("Explicit null check -> ${name.uppercase()}")
        } else {
            println("Explicit null check -> null value skipped")
        }

        // 2. safe call operator (?.)
        val safeUpper = name?.uppercase()
        println("Safe call operator -> $safeUpper")

        // 3. elvis operator (?:)
        val elvisUpper = name?.uppercase() ?: "UNKNOWN"
        println("Elvis operator -> $elvisUpper")

        // 4. assertion operator (!!) - only safe to use when we are certain the value isn't null
        if (name != null) {
            val assertedUpper = name!!.uppercase()
            println("Assertion operator -> $assertedUpper")
        } else {
            println("Assertion operator -> skipped (would throw NPE on null)")
        }

        println("-----")
    }
}

fun main() {

    convert(arrayOf("john", null, "merry", "robert"))
}
