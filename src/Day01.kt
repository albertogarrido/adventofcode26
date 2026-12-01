fun main() {
    fun part1(input: List<String>) = input
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedByDescending { it.value }
        .take(3)
        .fold(1) { acc, e -> acc * e.key.toInt() }

    fun part2(input: List<String>) = input
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedBy { it.value }
        .take(3)
        .fold(1) { acc, e -> acc * e.key.toInt() }

    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
