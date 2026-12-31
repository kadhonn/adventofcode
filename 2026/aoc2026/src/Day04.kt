object Day04 {
    val possibles = listOf('r', 'o', 'y', 'g', 'b', 'v')

    fun solveSingle(code: String): Int {
        var possibilities = listOf(Pair(StringBuilder(),0))

        while (true) {
            val newPossibilities = mutableListOf<Pair<StringBuilder,Int>>()
            for (possibility in possibilities) {
                val pattern = possibility.first
                val toTry = if (code[pattern.length] == '?') possibles else listOf(code[pattern.length])
                for (c in toTry) {
                    pattern.append(c)
                    if (tryPattern(code, pattern, pattern.length)) {
                        println(possibility)
                        return pattern.length
                    }
                    newPossibilities.add(Pair(StringBuilder(pattern),couldBePossible(code, pattern)))
                    pattern.setLength(pattern.length - 1)
                }
            }
            possibilities = newPossibilities.groupBy { it.second }.entries.minBy { it.key }.value
        }
    }

    private fun couldBePossible(code: String, pattern: StringBuilder): Int {
        var i = pattern.length + 1
        val length = code.length
        while (i < length) {
            if (tryPattern(code, pattern, i)) {
                return i
            }
            i++
        }
        println("!")
        return i
    }

    private fun tryPattern(code: String, pattern: StringBuilder, patternLength: Int): Boolean {
        if (pattern.isEmpty()) {
            return false
        }
        for (i in code.indices) {
            if (code[i] != '?') {
                if ((i % patternLength) < pattern.length) {
                    if (code[i] != pattern[i % patternLength]) {
                        return false
                    }
                }
            }
        }
        return true
    }

    fun run02(input: String) {
        val code = input.lines().joinToString("").trim()
        println(solveSingle(code))
    }
}
