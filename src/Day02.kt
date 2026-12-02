fun main() {
    fun part1(input: List<String>, index: Int): Int {
        val line = input[index]
        val waypoint = "roygbv"
        var current = 0
        var distance = 0
        line.forEach { c ->
            check(waypoint.contains(c)) {
                "waypoint $waypoint does not contain $c"
            }
            val indexOfNext = waypoint.indexOf(c)

            distance += if(indexOfNext > current) {
                indexOfNext - current
            } else if(indexOfNext == current) {
                waypoint.length
            } else {
                (waypoint.length - current) + indexOfNext
            }
            current = indexOfNext
        }
        return distance
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    val testInput = readInput("Day02_test")
    check(part1(testInput, 0) == 11) { "0 - Expected 11 was ${part1(testInput, 0)}"}
    check(part1(testInput, 1) == 30) {"1 - Expected 30 was ${part1(testInput, 1)}"}
    check(part1(testInput, 2) == 35) {"2 - Expected 35 was ${part1(testInput, 2)}"}
    check(part2(testInput) == 3)

    val input = readInput("Day02")
    part1(input, 0).println()
    part2(input).println()
}
