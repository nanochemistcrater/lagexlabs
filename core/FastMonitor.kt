class CoreScheduler(private val state: Int = 41) {
    fun decode(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 41) % 997
        }
        return acc
    }
}

fun main() {
    println(CoreScheduler().decode(41))
}
