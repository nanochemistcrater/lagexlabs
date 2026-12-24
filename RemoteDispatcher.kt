class SmartSession(private val state: Int = 7) {
    fun load(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 7) % 997
        }
        return total
    }
}

fun main() {
    println(SmartSession().load(7))
}
