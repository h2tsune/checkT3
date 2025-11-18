package controller

/**
 * Trait representing a game state in the State pattern.
 * 
 * Each state defines how the game controller responds to different events.
 * States are responsible for their own behavior and transitions to other states.
 */
trait GameState {
  
  /**
   * Handles the initialization of a new game
   * @param controller the game controller
   */
  def initializeGame(controller: GameController): Unit
  
  /**
   * Handles drawing cards for the current player
   * @param controller the game controller
   */
  def drawCards(controller: GameController): Unit
  
  /**
   * Handles playing a card from the current player's hand
   * @param controller the game controller
   * @param cardIndex the index of the card to play
   */
  def playCard(controller: GameController, cardIndex: Int): Unit
  
  /**
   * Handles the current player passing their turn
   * @param controller the game controller
   */
  def passTurn(controller: GameController): Unit
  
  /**
   * Handles calculating scores for both players
   * @param controller the game controller
   */
  def calculateScores(controller: GameController): Unit
  
  /**
   * Handles ending the current turn
   * @param controller the game controller
   */
  def endTurn(controller: GameController): Unit
  
  /**
   * Checks if the game should end (e.g., a player has no gems left)
   * @param controller the game controller
   * @return true if the game should end, false otherwise
   */
  def checkGameOver(controller: GameController): Boolean
}

