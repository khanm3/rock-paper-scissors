abstract class RPS() {
    enum class Choice { ROCK, PAPER, SCISSORS }
    enum class Outcome { PlayerOneWin, PlayerTwoWin, Tie }

    fun decideRound(playerOneChoice: Choice, playerTwoChoice: Choice): Outcome {
        return when (playerOneChoice) {
            Choice.ROCK -> when (playerTwoChoice) {
                Choice.ROCK -> Outcome.Tie
                Choice.PAPER -> Outcome.PlayerTwoWin
                Choice.SCISSORS -> Outcome.PlayerOneWin
            }
            Choice.PAPER -> when (playerTwoChoice) {
                Choice.ROCK -> Outcome.PlayerOneWin
                Choice.PAPER -> Outcome.Tie
                Choice.SCISSORS -> Outcome.PlayerTwoWin
            }
            Choice.SCISSORS -> when (playerTwoChoice) {
                Choice.ROCK -> Outcome.PlayerTwoWin
                Choice.PAPER -> Outcome.PlayerOneWin
                Choice.SCISSORS -> Outcome.Tie
            }
        }
    }

    abstract fun playRound()
    abstract fun play()
}

class HumanVsHumanRPS(val firstTo: Int) : RPS() {
    var playerOneScore = 0
    var playerTwoScore = 0
    val inputToChoice = mapOf(
        "rock" to Choice.ROCK,
        "paper" to Choice.PAPER,
        "scissors" to Choice.SCISSORS
    )
    val outcomeToMessage = mapOf(
        Outcome.PlayerOneWin to "Player one wins the round",
        Outcome.PlayerTwoWin to "Player two wins the round",
        Outcome.Tie to "Both hands are the same, tied round"
    )

    override fun playRound() {
        val playerXChoice = { x: String ->
            print("Player $x choice: ")
            var choice: String
            choice = readln()
            while (choice !in inputToChoice) {
                println("Not a valid choice. Valid choices include: rock, paper, and scissors. Try again:")
                choice = readln()
            }
            inputToChoice[choice] as Choice
        }

        val playerOneChoice = playerXChoice("one")
        val playerTwoChoice = playerXChoice("two")

        val outcome = decideRound(playerOneChoice, playerTwoChoice)
        println(outcomeToMessage[outcome])
    }

    override fun play() {
        playRound()
    }
}

fun main() {
    val humanVsHumanRPS = HumanVsHumanRPS(firstTo = 3)
    humanVsHumanRPS.play()
}