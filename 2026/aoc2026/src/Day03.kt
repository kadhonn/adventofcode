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
        val field = input.trim().split("\n")
            .map { it.toCharArray().map { it == '#' }.toList() }
        println(field)

        var count = 0
        for (y in field.indices) {
            for (x in field[y].indices) {
                for (deltaY in field.indices) {
                    for (deltaX in field[0].indices) {
                        if (deltaX > 0) {
                            val x1 = x
                            val y1 = y
                            val x2 = x + deltaX
                            val y2 = y + deltaY
                            val x3 = x + deltaX - deltaY
                            val y3 = y + deltaY + deltaX
                            val x4 = x - deltaY
                            val y4 = y + deltaX
                            if (
                                x1 >= 0 && x1 < field[0].size && y1 >= 0 && y1 < field.size
                                && x2 >= 0 && x2 < field[0].size && y2 >= 0 && y2 < field.size
                                && x3 >= 0 && x3 < field[0].size && y3 >= 0 && y3 < field.size
                                && x4 >= 0 && x4 < field[0].size && y4 >= 0 && y4 < field.size
                                && field[y1][x1]
                                && field[y2][x2]
                                && field[y3][x3]
                                && field[y4][x4]
                            ) {
//                                println("found")
//                                println(""+x1+" "+y1)
//                                println(""+x2+" "+y2)
//                                println(""+x3+" "+y3)
//                                println(""+x4+" "+y4)
                                count++
                            }
                        }
                    }
                }
            }
        }
        println(count)
    }
}
