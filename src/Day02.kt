fun main() {

    val waypoint = "roygbv"

    fun part1(input: List<String>, index: Int): Int {
        val program = input[index]
        var current = 0
        var distance = 0
        program.forEach { c ->
            check(waypoint.contains(c)) {
                "waypoint $waypoint does not contain $c"
            }
            val indexOfNext = waypoint.indexOf(c)

            distance += if (indexOfNext > current) {
                indexOfNext - current
            } else if (indexOfNext == current) {
                waypoint.length
            } else {
                (waypoint.length - current) + indexOfNext
            }
            current = indexOfNext
        }
        return distance
    }

    fun part2(input: List<String>, index: Int): Int {
       val program = input[index]
        val penalty = when {
            'o' in program -> 5
            'y' in program -> 4
            'g' in program -> 3
            'b' in program -> 2
            'v' in program -> 1
            else -> 0
        }
        return (program.length * 6) - penalty
    }


    val testInput = readInput("Day02_test")
    check(part1(testInput, 0) == 11) { "part 1 : 0 - Expected 11 was ${part1(testInput, 0)}" }
    check(part1(testInput, 1) == 30) { "part 1 : 1 - Expected 30 was ${part1(testInput, 1)}" }
    check(part1(testInput, 2) == 35) { "part 1 : 2 - Expected 35 was ${part1(testInput, 2)}" }

    check(part2(testInput, 3) == 33) { "part 2 : 3 - Expected 33 was ${part1(testInput, 3)}" }
    check(part2(testInput, 4) == 55) { "part 2 : 4 - Expected 55 was ${part1(testInput, 4)}" }
    check(part2(testInput, 5) == 103) { "part 2 : 5 - Expected 103 was ${part1(testInput, 5)}" }

    val input = readInput("Day02")
    part1(input, 0).println()
    part2(input, 0).println()
}

