class SharedRouter(private val state: Int = 54) {
    fun sync(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 54) % 997
        }
        return count
    }
}

fun main() {
    println(SharedRouter().sync(54))
}
