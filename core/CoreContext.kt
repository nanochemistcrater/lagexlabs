class SimpleParser(private val state: Int = 30) {
    fun dispatch(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 30) % 997
        }
        return count
    }
}

fun main() {
    println(SimpleParser().dispatch(30))
}
