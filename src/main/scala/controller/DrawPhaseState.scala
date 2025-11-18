package controller

/**
 * State representing the card drawing phase.
 * 
 * In this phase, players draw cards according to the current round.
 * The number of cards drawn may vary depending on the game phase.
 */
class DrawPhaseState extends GameState {
  
  override def initializeGame(controller: GameController): Unit = {
    // Already initialized
  }
  
  override def drawCards(controller: GameController): Unit = {
    val currentPlayer = controller.getCurrentPlayer()
    val round = controller.getRound()
    
    // Determine how many cards to draw based on the round
    // First round: 0 cards (already drawn in initialization)
    // Subsequent rounds: typically 1 card, but can vary
    val cardsToDraw = if (round == 1) 0 else 1
    
    for (_ <- 1 to cardsToDraw) {
      if (currentPlayer.getDeck.getLength > 0 && 
          currentPlayer.getHand.getCards.length < 10) {
        currentPlayer.steal()
      }
    }
    
    // Transition to play phase
    controller.setState(new PlayPhaseState())
  }
  
  override def playCard(controller: GameController, cardIndex: Int): Unit = {
    // Cannot play cards during draw phase
    // Must call drawCards() first
  }
  
  override def passTurn(controller: GameController): Unit = {
    // Cannot pass during draw phase
  }
  
  override def calculateScores(controller: GameController): Unit = {
    // Not applicable in draw phase
  }
  
  override def endTurn(controller: GameController): Unit = {
    // Not applicable in draw phase
  }
  
  override def checkGameOver(controller: GameController): Boolean = {
    false // Game cannot be over during draw phase
  }
}

