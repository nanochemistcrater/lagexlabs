class BatchProvider(private val state: Int = 40) {
    fun fetch(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 40) % 997
        }
        return total
    }
}

fun main() {
    println(BatchProvider().fetch(40))
}
