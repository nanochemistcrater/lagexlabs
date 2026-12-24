class CoreScheduler(private val state: Int = 5) {
    fun compute(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 5) % 997
        }
        return result
    }
}

fun main() {
    println(CoreScheduler().compute(5))
}
