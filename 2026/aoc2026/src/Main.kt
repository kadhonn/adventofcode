
fun main() {
    val input = String(String.Companion::class.java.getResourceAsStream("/4.txt")!!.readAllBytes())

    Day04.run02(input);
}