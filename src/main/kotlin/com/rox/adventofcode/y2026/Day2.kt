package com.rox.adventofcode.y2026

import com.rox.adventofcode.puzzleInputFromFile
import kotlin.collections.forEach

private val pattern = "roygbv"
private val programA1 = "obbvb" //16
private val programA2 = "roygbv" //11
private val programA3 = "vbgyor" //30
private val programA4 = "vvvvvv" //35

private val programB1 = "rybryb" //rrbbyy, 32
private val programB2 = "vrvbvg" //rvvvbg, 33
private val programB3 = "groovyyoyo" //..., 55
private val programB4 = "roygbvroygbvroygbv" //..., 103

val distanceLookup = arrayOf(
    intArrayOf(6, 1, 2, 3, 4, 5),
    intArrayOf(5, 6, 1, 2, 3, 4),
    intArrayOf(4, 5, 6, 1, 2, 3),
    intArrayOf(3, 4, 5, 6, 1 ,2),
    intArrayOf(2, 3, 4, 5, 6 ,1),
    intArrayOf(1, 2, 3, 4, 5 ,6)
)

val k : Map<Char, Int> = mapOf('r' to 0, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5)

fun main() {
    println("Sample Input A1: ${solutionA(programA1)}")
    println("Sample Input A2: ${solutionA(programA2)}")
    println("Sample Input A3: ${solutionA(programA3)}")
    println("Sample Input A4: ${solutionA(programA4)}")
    println("Part A: ${solutionA(puzzleInputFromFile("src/main/kotlin/com/rox/adventofcode/y2026/Day2.input"))}")

    println("Sample Input B1: ${solutionB(programB1)}")
    println("Sample Input B2: ${solutionB(programB2)}")
    println("Sample Input B3: ${solutionB(programB3)}")
    println("Sample Input B4: ${solutionB(programB4)}")
    println("Part B: ${solutionB(puzzleInputFromFile("src/main/kotlin/com/rox/adventofcode/y2026/Day2.input"))}")
}

/**
 * Answer: 3716
 */
private fun solutionA(program: String): Any {
    val program = program.toCharArray()

    var travelled = 0
    var currentLocation = k.getValue(pattern[0])
    program.forEach { nextCharacter ->
        val nextLocation = k.getValue(nextCharacter)
        travelled += distanceLookup[currentLocation][nextLocation]
        currentLocation = nextLocation
    }

    return travelled
}

/**
 * Answer: 6217
 */
private fun solutionB(program: String): Any {
    val programOptions = program.toCharArray().toMutableList()

    var currentCharacter = pattern[0]
    var currentLocation = k.getValue(currentCharacter)

    var solutionProgram = ""
    var travelled = 0

    for (steps in programOptions.indices){
        //Map of instruction to distance from current, ordered, first selected
        val bestOption = programOptions.map { programInstruction ->
            programInstruction to distanceLookup[currentLocation][k.getValue(
                programInstruction
            )]
        }.maxByOrNull { it.second }!!

        //Move on
        currentCharacter = bestOption.first
        currentLocation = k.getValue(currentCharacter)

        //Record path
        solutionProgram += bestOption.first
        travelled += bestOption.second

        //Cleanup
        programOptions.remove(bestOption.first)
    }

    return "$travelled ($solutionProgram)"
}

