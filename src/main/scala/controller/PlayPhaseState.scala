package controller

import player.ComputerPlayer

/**
 * State representing the card playing phase.
 * 
 * In this phase, players can:
 * - Play cards from their hand
 * - Pass their turn
 * - The game alternates between human and computer player
 */
class PlayPhaseState extends GameState {
  
  override def initializeGame(controller: GameController): Unit = {
    // Already initialized
  }
  
  override def drawCards(controller: GameController): Unit = {
    // Cannot draw cards during play phase
  }
  
  override def playCard(controller: GameController, cardIndex: Int): Unit = {
    val currentPlayer = controller.getCurrentPlayer()
    
    // Validate card index
    if (cardIndex < 0 || cardIndex >= currentPlayer.getHand.getCards.length) {
      return // Invalid index, do nothing
    }
    
    // Play the card
    currentPlayer.play(cardIndex)
    
    // If it's the computer's turn, let it play automatically
    if (controller.isComputerTurn()) {
      handleComputerTurn(controller)
    }
  }
  
  /**
   * Handles the computer player's turn automatically
   */
  private def handleComputerTurn(controller: GameController): Unit = {
    val computerPlayer = controller.getCurrentPlayer().asInstanceOf[ComputerPlayer]
    val opponentSection = controller.getBoard().getPlayerSection
    
    val passed = computerPlayer.playTurn(opponentSection)
    
    if (passed) {
      // Computer passed, end turn
      endTurn(controller)
    }
    // If computer played a card, it will continue in play phase
    // until it decides to pass or runs out of cards
  }
  
  override def passTurn(controller: GameController): Unit = {
    endTurn(controller)
  }
  
  override def calculateScores(controller: GameController): Unit = {
    val board = controller.getBoard()
    val playerScore = board.getPlayerSection.boardSectionStr()
    val opponentScore = board.getOpponentSection.boardSectionStr()
    
    controller.setPlayerScore(playerScore)
    controller.setOpponentScore(opponentScore)
  }
  
  override def endTurn(controller: GameController): Unit = {
    // Calculate scores before ending turn
    calculateScores(controller)
    
    // Switch to turn end state
    controller.setState(new TurnEndState())
    controller.endTurn()
  }
  
  override def checkGameOver(controller: GameController): Boolean = {
    val humanPlayer = controller.getHumanPlayer()
    val computerPlayer = controller.getComputerPlayer()
    
    humanPlayer.getGems <= 0 || computerPlayer.getGems <= 0
  }
}

