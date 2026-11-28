package oop_162829_jeremykaunang.week12

fun divide(a: Int, b: Int): Int {
    try {
        return a / b
    } catch (e: ArithmeticException) {
        println("Error: ${e.message}")
        return -1
    } finally {
        println("Division attempt finished")
    }

    fun main() {
        println("=== TEST TRY AS EXPRESSION ===")
        val inputString = "123A"

        // try directly returns the parsed result, or -1 on failure
        val result: Int = try {
            Integer.parseInt(inputString)
        } catch (e: NumberFormatException) {
            -1
        }

        println("Hasil parsing: $result")
    }
}