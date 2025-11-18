package controller

/**
 * State representing the end of the game.
 * 
 * This is a terminal state - the game has ended and no further actions are allowed.
 * The winner is determined based on which player still has gems remaining.
 */
class GameOverState extends GameState {
  
  override def initializeGame(controller: GameController): Unit = {
    // Game is over, cannot initialize
  }
  
  override def drawCards(controller: GameController): Unit = {
    // Game is over, cannot draw cards
  }
  
  override def playCard(controller: GameController, cardIndex: Int): Unit = {
    // Game is over, cannot play cards
  }
  
  override def passTurn(controller: GameController): Unit = {
    // Game is over, cannot pass turn
  }
  
  override def calculateScores(controller: GameController): Unit = {
    // Final scores can be calculated, but game is already over
    val board = controller.getBoard()
    val playerScore = board.getPlayerSection.boardSectionStr()
    val opponentScore = board.getOpponentSection.boardSectionStr()
    
    controller.setPlayerScore(playerScore)
    controller.setOpponentScore(opponentScore)
  }
  
  override def endTurn(controller: GameController): Unit = {
    // Game is over, cannot end turn
  }
  
  override def checkGameOver(controller: GameController): Boolean = {
    true // Game is always over in this state
  }
  
  /**
   * Gets the winner of the game
   * @param controller the game controller
   * @return Some(player name) if there's a winner, None if it's a tie
   */
  def getWinner(controller: GameController): Option[String] = {
    val humanPlayer = controller.getHumanPlayer()
    val computerPlayer = controller.getComputerPlayer()
    
    if (humanPlayer.getGems > 0 && computerPlayer.getGems <= 0) {
      Some(humanPlayer.getName)
    } else if (computerPlayer.getGems > 0 && humanPlayer.getGems <= 0) {
      Some(computerPlayer.getName)
    } else {
      None // Tie or both have gems (shouldn't happen, but handle gracefully)
    }
  }
}

