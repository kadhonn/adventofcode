object Day04 {
    val possibles = listOf('r', 'o', 'y', 'g', 'b', 'v')
    fun run01(input: String) {
        println(
            input.lines()
                .filter { it.isNotBlank() }
                .map {
                    solveSingle(it.trim())
                }.sum()
        )
    }

    fun solveSingle(code: String): Int {
        val possibles = code.toCharArray().toList().distinct()
        if (possibles.size == 1) {
            return 1
        }
        for (length in 1..code.length) {
            val sb = StringBuilder()
            if (recursiveSearch(code, possibles, sb, length)) {
                return length
            }
        }
        throw IllegalStateException("???")
    }

    private fun recursiveSearch(code: String, possibles: List<Char>, sb: StringBuilder, length: Int): Boolean {
        if (length == 0) {
            return tryPattern(code, sb.toString())
        }
        for (c in possibles) {
            sb.append(c)
            if (recursiveSearch(code, possibles, sb, length - 1)) {
                return true
            }
            sb.setLength(sb.length - 1)
        }
        return false
    }

    private fun tryPattern(code: String, pattern: String): Boolean {
        for (i in code.indices) {
            if (code[i] != '?') {
                if (code[i] != pattern[i % pattern.length]) {
                    return false
                }
            }
        }
        return true
    }

    fun run02(input: String) {
    }
}
