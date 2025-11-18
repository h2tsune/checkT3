package controller

import board.Board

/**
 * State representing the end of a turn.
 * 
 * In this state:
 * - Calculate the winner of the round
 * - Reduce gems of the losing player
 * - Clear the board
 * - Switch to the next player's turn
 */
class TurnEndState extends GameState {
  
  override def initializeGame(controller: GameController): Unit = {
    // Already initialized
  }
  
  override def drawCards(controller: GameController): Unit = {
    // Not applicable in turn end state
  }
  
  override def playCard(controller: GameController, cardIndex: Int): Unit = {
    // Cannot play cards during turn end
  }
  
  override def passTurn(controller: GameController): Unit = {
    // Not applicable in turn end state
  }
  
  override def calculateScores(controller: GameController): Unit = {
    val board = controller.getBoard()
    val playerScore = board.getPlayerSection.boardSectionStr()
    val opponentScore = board.getOpponentSection.boardSectionStr()
    
    controller.setPlayerScore(playerScore)
    controller.setOpponentScore(opponentScore)
  }
  
  override def endTurn(controller: GameController): Unit = {
    // Calculate final scores
    calculateScores(controller)
    
    val playerScore = controller.getPlayerScore()
    val opponentScore = controller.getOpponentScore()
    
    // Determine round winner and reduce gems
    if (playerScore > opponentScore) {
      // Player wins, opponent loses a gem
      val computerPlayer = controller.getComputerPlayer()
      computerPlayer.setGems(computerPlayer.getGems - 1)
    } else if (opponentScore > playerScore) {
      // Computer wins, player loses a gem
      val humanPlayer = controller.getHumanPlayer()
      humanPlayer.setGems(humanPlayer.getGems - 1)
    }
    // If tie, no one loses gems
    
    // Clear the board for next round
    clearBoard(controller.getBoard())
    
    // Check if game is over
    if (controller.checkGameOver()) {
      controller.setState(new GameOverState())
    } else {
      // Switch to next player and start new round
      controller.switchPlayer()
      controller.incrementRound()
      controller.setState(new DrawPhaseState())
    }
  }
  
  /**
   * Clears all cards from the board (except weather zone, which persists)
   */
  private def clearBoard(gameBoard: Board): Unit = {
    val playerSection = gameBoard.getPlayerSection
    val opponentSection = gameBoard.getOpponentSection
    
    // Clear all unit cards from both sections
    clearSection(playerSection)
    clearSection(opponentSection)
  }
  
  /**
   * Clears all unit cards from a board section
   */
  private def clearSection(section: board.BoardSection): Unit = {
    val cards = section.getCards.toList // Create a copy to avoid modification during iteration
    cards.foreach(card => {
      section.getMeleeZone.remove(card)
      section.getRangedZone.remove(card)
      section.getSiegeZone.remove(card)
    })
  }
  
  override def checkGameOver(controller: GameController): Boolean = {
    val humanPlayer = controller.getHumanPlayer()
    val computerPlayer = controller.getComputerPlayer()
    
    humanPlayer.getGems <= 0 || computerPlayer.getGems <= 0
  }
}

