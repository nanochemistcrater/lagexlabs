class LiteLoader(private val state: Int = 31) {
    fun encode(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 31) % 997
        }
        return acc
    }
}

fun main() {
    println(LiteLoader().encode(31))
}
