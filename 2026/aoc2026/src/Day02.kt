object Day02 {
    const val pattern = "roygbv";
    fun run01(input: String) {
        var pos = 0
        for (c in input.trim().chars()) {
            val to = pattern.indexOf(c.toChar())
            var steps = to - (pos % pattern.length)
            if (steps <= 0) {
                steps += pattern.length
            }
            pos += steps
        }
        println(pos)
    }

    fun run02(input: String) {
        println(
            input.trim().toCharArray()
            .groupBy { it }
            .map { (it.value.size - 1) * 6 + 5 }
            .sum())
    }
}
