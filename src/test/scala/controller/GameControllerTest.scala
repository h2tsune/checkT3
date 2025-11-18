package controller

import munit.FunSuite
import board.BoardSection

/**
 * Test suite for GameController class.
 * 
 * Tests basic controller functionality including:
 * - Game initialization
 * - State transitions
 * - Score calculation
 * - Game over detection
 */
class GameControllerTest extends FunSuite {
  
  var controller: GameController = _
  
  override def beforeEach(context: GameControllerTest.this.BeforeEach): Unit = {
    controller = new GameController()
  }
  
  /**
   * Tests that the game can be initialized
   */
  test("GameController - Initialize game") {
    controller.initializeGame()
    
    // After initialization, board and players should be set
    assert(controller.getBoard() != null)
    assert(controller.getHumanPlayer() != null)
    assert(controller.getComputerPlayer() != null)
    
    // Should transition to DrawPhaseState after initialization
    assert(controller.getState.isInstanceOf[DrawPhaseState])
  }
  
  /**
   * Tests that players are created with correct initial state
   */
  test("GameController - Players initialized correctly") {
    controller.initializeGame()
    
    val humanPlayer = controller.getHumanPlayer()
    val computerPlayer = controller.getComputerPlayer()
    
    // Players should have initial gems
    assertEquals(humanPlayer.getGems, 2)
    assertEquals(computerPlayer.getGems, 2)
    
    // Players should have decks
    assert(humanPlayer.getDeck != null)
    assert(computerPlayer.getDeck != null)
    
    // Players should have hands
    assert(humanPlayer.getHand != null)
    assert(computerPlayer.getHand != null)
  }
  
  /**
   * Tests that the board is created correctly
   */
  test("GameController - Board initialized correctly") {
    controller.initializeGame()
    
    val board = controller.getBoard()
    
    // Board should have player and opponent sections
    assert(board.getPlayerSection != null)
    assert(board.getOpponentSection != null)
    
    // Board should have a weather zone
    assert(board.getWeatherZone != null)
  }
  
  /**
   * Tests that scores can be calculated
   */
  test("GameController - Calculate scores") {
    controller.initializeGame()
    
    // Move to play phase to enable score calculation
    controller.drawCards()
    
    // Calculate scores (should be 0 initially as no cards are played)
    controller.calculateScores()
    
    val playerScore = controller.getPlayerScore()
    val opponentScore = controller.getOpponentScore()
    
    // Initially scores should be 0
    assertEquals(playerScore, 0)
    assertEquals(opponentScore, 0)
  }
  
  /**
   * Tests that game over is detected when a player has no gems
   */
  test("GameController - Game over detection") {
    controller.initializeGame()
    
    val humanPlayer = controller.getHumanPlayer()
    val computerPlayer = controller.getComputerPlayer()
    
    // Move to a state that can check game over (PlayPhaseState)
    controller.drawCards()
    
    // Initially game should not be over
    assert(!controller.checkGameOver())
    
    // Set a player's gems to 0
    humanPlayer.setGems(0)
    
    // Now game should be over
    assert(controller.checkGameOver())
  }
  
  /**
   * Tests that the round counter increments
   */
  test("GameController - Round counter") {
    controller.initializeGame()
    
    // Initially round should be 1
    assertEquals(controller.getRound(), 1)
    
    // Increment round
    controller.incrementRound()
    
    // Round should now be 2
    assertEquals(controller.getRound(), 2)
  }
  
  /**
   * Tests that player switching works
   */
  test("GameController - Switch player") {
    controller.initializeGame()
    
    // Initially current player should be human
    val initialPlayer = controller.getCurrentPlayer()
    assertEquals(initialPlayer.getName, "Player")
    
    // Switch player
    controller.switchPlayer()
    
    // Now current player should be computer
    val newPlayer = controller.getCurrentPlayer()
    assertEquals(newPlayer.getName, "Computer")
    
    // Switch back
    controller.switchPlayer()
    
    // Should be human again
    val backToHuman = controller.getCurrentPlayer()
    assertEquals(backToHuman.getName, "Player")
  }
  
  /**
   * Tests that isComputerTurn works correctly
   */
  test("GameController - Is computer turn") {
    controller.initializeGame()
    
    // Initially should be human's turn
    assert(!controller.isComputerTurn())
    
    // Switch to computer
    controller.switchPlayer()
    
    // Now should be computer's turn
    assert(controller.isComputerTurn())
  }
}

