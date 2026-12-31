object Day04 {
    fun run02(input: String) {
        val code = input.lines().joinToString("").trim()

        sizeloop@ for (size in 1..code.length) {
            val pattern = Array<Char?>(size) { null }
            for (i in code.indices) {
                if (code[i] != '?') {
                    if (pattern[i % size] == null) {
                        pattern[i % size] = code[i]
                    } else {
                        if (pattern[i % size] != code[i]) {
                            continue@sizeloop
                        }
                    }
                }
            }
            println(size)
            return
        }
    }
}
