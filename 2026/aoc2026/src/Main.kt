
fun main() {
    val input = String(String.Companion::class.java.getResourceAsStream("/3.txt")!!.readAllBytes())

    Day03.run02(input);
}