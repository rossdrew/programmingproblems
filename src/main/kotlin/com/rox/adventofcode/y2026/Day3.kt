package com.rox.adventofcode.y2026

import com.rox.adventofcode.y2018.Coordinate
import kotlin.collections.filter

private val oneSquareA = """
#...#
.....
.....
.....
#...#
""".trimIndent()
private val oneSquareB = """
.#..#
.....
.....
.#..#
.....
""".trimIndent()
private val oneSquareC = """
....
.....
.##..
.##..
.....
""".trimIndent()
private val oneSquareD = """
#.###
.##.#
##.##
.#.#.
.##.#
""".trimIndent()

private val twoSquareA = """
#..#
.##.
.##.
#..#
""".trimIndent()

private val twoSquareB = """
#...#
.....
..#.#
.....
#.#.#
""".trimIndent()

private val twoSquareC = """
#...#..
.......
..#...#
.......
#...#..
.......
..#...#
""".trimIndent()

private val twoSquareD = """
.##..
.##.#
.....
#.##.
..##.
""".trimIndent()

private val fiveSquare = """
#.#.#
.....
#.#.#
.....
#.#.#
""".trimIndent()

private val fullThirtySquare = """
#####
#####
#####
#####
#####
""".trimIndent()

private val oneSquareARotated = """
.#...
....#
.....
#....
...#.
""".trimIndent()


fun main() {
//    for (grid in arrayOf(oneSquareA, oneSquareB, oneSquareC, oneSquareD)) {
//        println("Expected 1 square, got: ${solutionA(grid)}")
//    }
//    for (grid in arrayOf(twoSquareA, twoSquareB, twoSquareC, twoSquareD)) {
//        println("Expected 2 squares, got: ${solutionA(grid)}")
//    }
//    println("Expected 5 squares, got: ${solutionA(fiveSquare)}")
//    println("Expected 30 squares, got: ${solutionA(fullThirtySquare)}")

//    println("Part A: ${solutionA(puzzleInputFromFile("src/main/kotlin/com/rox/adventofcode/y2026/Day3.input"))}")

    println("Sample Input B: ${solutionB(oneSquareA)}")
    //println("Part B: ${solutionB(puzzleInputFromFile("src/main/kotlin/com/rox/adventofcode/y2026/Day3.input"))}")
}

/**
 *
 *
 * Answer: ???
 */
private fun solutionA(input: String): Any {
    val grid = input.split('\n').map { it.trim().toCharArray() }.toList()

    var squareCount = 0;
    //For every row
    for (x in grid.indices) {
        if (grid[x].filter { it == '#' }.size < 2) { //No square can exist from a row with one corner '.#...'
            continue
        }
        //For every column
        for (y in grid[0].indices) {
            //For each tree
            if (grid[x][y] == '#') {
                //and each possible pair of that tree
                for (y2 in y+1 until grid.size) {
                    if (grid[x][y2] == '#') {
                        //does there exist an equidistant, vertical pair
                        val proposedEdgeSize = y2-y
                        val expectedLowerEdgeLocation = x + proposedEdgeSize
                        if (expectedLowerEdgeLocation < grid.size) {
                            if (grid[expectedLowerEdgeLocation][y] == '#' && grid[expectedLowerEdgeLocation][y2] == '#') {
                                //Then we have a square
                                squareCount++
                            }
                        }
                    }
                }
            }
        }
    }

    return squareCount;
}

/**
 *
 * Answer: ???
 */
private fun solutionB(input: String): Any {
    val grid = input.split('\n').map { it.trim().toCharArray() }.toList()

    var squareCount = 0;
    //For every row
    for (x in grid.indices) {
        if (grid[x].filter { it == '#' }.size < 2) { //No square can exist from a row with one corner '.#...'
            continue
        }
        //For every column
        for (y in grid[0].indices) {
            //For each tree
            if (grid[x][y] == '#') {
                //earch the lower right hand space for potential edge tree
                for (dx in 1 until grid.size) {
                    for (dy in 0 until grid.size) {
                        if (grid[x+dx][y+dy] == '#') {
                            //TODO replay the pattern rotated to check for other corners

                        }
                    }
                }
            }
        }
    }

    return "Not implemented yet"
}

