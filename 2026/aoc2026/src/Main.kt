
fun main() {
    val input = String(String.Companion::class.java.getResourceAsStream("/2.txt")!!.readAllBytes())

    Day02.run02(input);
}