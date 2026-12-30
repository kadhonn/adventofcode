object Day03 {
    fun run01(input: String) {
        val field = input.trim().split("\n")
            .map { it.toCharArray().map { it == '#' }.toList() }
        println(field)

        var count = 0
        for (size in 1..field.size) {
            for (y in field.indices) {
                for (x in field[y].indices) {
                    if (x + size < field[y].size && y + size < field.size) {
                        if (
                            field[y][x] && field[y + size][x] && field[y][x + size] && field[y + size][x + size]
                        ) {
                            count++
                        }
                    }
                }
            }
        }
        println(count)
    }

    fun run02(input: String) {
    }
}
