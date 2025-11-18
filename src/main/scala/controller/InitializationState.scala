package controller

import board.{Board, BoardSection}
import player.{ComputerPlayer, Player}

/**
 * State representing the game initialization phase.
 * 
 * This state is responsible for setting up a new game:
 * - Creating the board
 * - Creating players (human and computer)
 * - Creating decks for each player
 * - Drawing initial cards
 */
class InitializationState extends GameState {
  
  override def initializeGame(controller: GameController): Unit = {
    // Create board sections
    val playerSection = BoardSection()
    val opponentSection = BoardSection()
    
    // Create board
    val board = Board(playerSection, opponentSection)
    controller.setBoard(board)
    
    // Create players
    val humanPlayer = Player("Player", playerSection)
    val computerPlayer = ComputerPlayer("Computer", opponentSection)
    controller.setPlayers(humanPlayer, computerPlayer)
    
    // Draw initial cards (typically 10 cards at the start)
    drawInitialCards(humanPlayer, 10)
    drawInitialCards(computerPlayer, 10)
    
    // Transition to draw phase
    controller.setState(new DrawPhaseState())
  }
  
  /**
   * Draws initial cards for a player
   * @param player the player to draw cards for
   * @param amount the number of cards to draw
   */
  private def drawInitialCards(player: Player, amount: Int): Unit = {
    for (_ <- 1 to amount) {
      if (player.getDeck.getLength > 0 && player.getHand.getCards.length < 10) {
        player.steal()
      }
    }
  }
  
  override def drawCards(controller: GameController): Unit = {
    // Not applicable in initialization state
  }
  
  override def playCard(controller: GameController, cardIndex: Int): Unit = {
    // Not applicable in initialization state
  }
  
  override def passTurn(controller: GameController): Unit = {
    // Not applicable in initialization state
  }
  
  override def calculateScores(controller: GameController): Unit = {
    // Not applicable in initialization state
  }
  
  override def endTurn(controller: GameController): Unit = {
    // Not applicable in initialization state
  }
  
  override def checkGameOver(controller: GameController): Boolean = {
    false // Game cannot be over during initialization
  }
}

