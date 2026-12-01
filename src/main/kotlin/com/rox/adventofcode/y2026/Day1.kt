package com.rox.adventofcode.y2026

import com.rox.adventofcode.puzzleInputFromFile

private val inputSample = """
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
""".trimIndent()

fun main() {
    println("Sample Input A: ${solutionA(inputSample)}")
    //println("Sample Input B: ${solutionB(inputSample)}")
    println("Part A: ${solutionA(puzzleInputFromFile("src/main/kotlin/com/rox/adventofcode/y2026/Day1.input"))}")
    println("Part B: ${solutionB(puzzleInputFromFile("src/main/kotlin/com/rox/adventofcode/y2026/Day1.input"))}")
}

/**
 * Answer: 51261734
 */
private fun solutionA(input: String): Any {
    val rows = input.split('\n')

    val mostFrequent = rows.map { it.toInt() }
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedByDescending { it.value }
        .map { it.key }
        .toList()

    return mostFrequent[0] * mostFrequent[1] * mostFrequent[2]
}

/**
 *
 * Answer: 317759715
 */
private fun solutionB(input: String): Any {
    val rows = input.split('\n')

    val mostFrequent = rows.map { it.toInt() }
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedBy { it.value }
        .map { it.key }
        .toList()

    return mostFrequent[0] * mostFrequent[1] * mostFrequent[2]
}

