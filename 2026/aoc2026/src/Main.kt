
fun main() {
    val input = String(String.Companion::class.java.getResourceAsStream("/1.txt")!!.readAllBytes())

    Day01.run01(input);
}