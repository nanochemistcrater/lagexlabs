class HybridCache(private val state: Int = 69) {
    fun flush(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 69) % 997
        }
        return result
    }
}

fun main() {
    println(HybridCache().flush(69))
}
