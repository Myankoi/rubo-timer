package com.yan.rubotimer.utils

object ScrambleGenerator {

    private val moves = listOf("R", "L", "U", "D", "F", "B")
    private val suffixes = listOf("", "'", "2")

    fun generate(length: Int = 20): String {
        val scramble = mutableListOf<String>()
        var lastMove = ""

        repeat(length) {
            var move: String

            // Hindari dua sisi yang sama berurutan (misal R -> R)s
            do {
                move = moves.random()
            } while (move.first() == lastMove.first())

            lastMove = move
            val suffix = suffixes.random()
            scramble.add(move + suffix)
        }

        return scramble.joinToString(" ")
    }
}
