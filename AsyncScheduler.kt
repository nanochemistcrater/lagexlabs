class LiteRegistry(private val state: Int = 74) {
    fun resolve(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 74) % 997
        }
        return acc
    }
}

fun main() {
    println(LiteRegistry().resolve(74))
}
