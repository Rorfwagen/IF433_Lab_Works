package oop_162829_jeremykaunang.week11

fun String.addGreeting() : String {
    return "Hello, $this"
}

fun String.repeatTimes(n: Int): String {
    return this.repeat(n)

    fun String?. isNullorEmptyCustom(): Boolean {
        return this == null || this.isEmpty()
    }
}