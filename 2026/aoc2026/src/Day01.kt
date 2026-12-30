object Day01 {
    fun run01(input: String) {
        println(
            input.split("\n")
                .filter { it.isNotBlank() }
                .map { it.toInt() }
                .groupBy { it }
                .entries
                .sortedBy { it.value.size }
                .reversed()
                .take(3)
                .map { it.key }
                .reduce { acc, i -> i * acc })
    }
    fun run02(input: String) {
        println(
            input.split("\n")
                .filter { it.isNotBlank() }
                .map { it.toInt() }
                .groupBy { it }
                .entries
                .sortedBy { it.value.size }
                .take(3)
                .map { it.key }
                .reduce { acc, i -> i * acc })
    }
}
