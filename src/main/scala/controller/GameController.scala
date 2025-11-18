package controller

import board.Board
import player.{Player, ComputerPlayer, TPlayer}

/**
 * Main game controller that manages the game flow using the State pattern.
 * 
 * The controller delegates game logic to the current state, which handles
 * events and transitions to other states as needed.
 */
class GameController {
  
  /** Current game state */
  private var state: GameState = new InitializationState()
  
  /** The game board */
  private var board: Option[Board] = None
  
  /** Human player */
  private var humanPlayer: Option[Player] = None
  
  /** Computer player */
  private var computerPlayer: Option[ComputerPlayer] = None
  
  /** Current player (alternates between human and computer) */
  private var currentPlayer: Option[TPlayer] = None
  
  /** Current round number */
  private var round: Int = 1
  
  /** Player's current score */
  private var playerScore: Int = 0
  
  /** Opponent's current score */
  private var opponentScore: Int = 0
  
  /**
   * Initializes a new game
   */
  def initializeGame(): Unit = {
    state.initializeGame(this)
  }
  
  /**
   * Draws cards for the current player
   */
  def drawCards(): Unit = {
    state.drawCards(this)
  }
  
  /**
   * Plays a card from the current player's hand
   * @param cardIndex the index of the card to play
   */
  def playCard(cardIndex: Int): Unit = {
    state.playCard(this, cardIndex)
  }
  
  /**
   * Current player passes their turn
   */
  def passTurn(): Unit = {
    state.passTurn(this)
  }
  
  /**
   * Calculates scores for both players
   */
  def calculateScores(): Unit = {
    state.calculateScores(this)
  }
  
  /**
   * Ends the current turn
   */
  def endTurn(): Unit = {
    state.endTurn(this)
  }
  
  /**
   * Checks if the game is over
   * @return true if the game should end, false otherwise
   */
  def checkGameOver(): Boolean = {
    state.checkGameOver(this)
  }
  
  // Getters and setters for internal state management
  
  def setState(newState: GameState): Unit = {
    this.state = newState
  }
  
  def getState: GameState = state
  
  def setBoard(newBoard: Board): Unit = {
    this.board = Some(newBoard)
  }
  
  def getBoard(): Board = {
    board.getOrElse(throw new IllegalStateException("Board not initialized"))
  }
  
  def setPlayers(human: Player, computer: ComputerPlayer): Unit = {
    this.humanPlayer = Some(human)
    this.computerPlayer = Some(computer)
    this.currentPlayer = Some(human) // Human player starts
  }
  
  def getHumanPlayer(): Player = {
    humanPlayer.getOrElse(throw new IllegalStateException("Human player not initialized"))
  }
  
  def getComputerPlayer(): ComputerPlayer = {
    computerPlayer.getOrElse(throw new IllegalStateException("Computer player not initialized"))
  }
  
  def getCurrentPlayer(): TPlayer = {
    currentPlayer.getOrElse(throw new IllegalStateException("Current player not set"))
  }
  
  def switchPlayer(): Unit = {
    currentPlayer match {
      case Some(player) if player == humanPlayer.get =>
        currentPlayer = computerPlayer
      case Some(player) if player == computerPlayer.get =>
        currentPlayer = humanPlayer
      case _ =>
        throw new IllegalStateException("Cannot switch player: invalid state")
    }
  }
  
  def isComputerTurn(): Boolean = {
    currentPlayer match {
      case Some(player) => player == computerPlayer.get
      case None => false
    }
  }
  
  def getRound(): Int = round
  
  def incrementRound(): Unit = {
    round += 1
  }
  
  def setPlayerScore(score: Int): Unit = {
    this.playerScore = score
  }
  
  def getPlayerScore(): Int = playerScore
  
  def setOpponentScore(score: Int): Unit = {
    this.opponentScore = score
  }
  
  def getOpponentScore(): Int = opponentScore
  
  /**
   * Gets the winner of the game (if game is over)
   * @return Some(player name) if there's a winner, None otherwise
   */
  def getWinner(): Option[String] = {
    state match {
      case gameOver: GameOverState => gameOver.getWinner(this)
      case _ => None
    }
  }
  
  /**
   * Checks if the game has ended
   * @return true if the game is in GameOverState, false otherwise
   */
  def isGameOver(): Boolean = {
    state.isInstanceOf[GameOverState]
  }
}

