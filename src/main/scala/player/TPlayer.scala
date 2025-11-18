package player
import card.Card
import board.BoardSection
import deck.Deck
import hand.Hand

/**
 * Trait representing a player in the game.
 *
 * A player has a name, a collection of gems (hit points), a deck of cards to draw from,
 * a hand of cards to play, and a board side where cards are placed. This trait defines
 * the contract for all player implementations in the game.
 */
trait TPlayer {

  /** Gets the player's name */
  def getName: String

  /** Gets the player's current gem count */
  def getGems: Int

  /** Gets the player's deck */
  def getDeck: Deck

  /** Gets the player's hand */
  def getHand: Hand

  /** Gets the player's BoardSection */
  def getSection: BoardSection

  /**
   * Plays a card from hand according to an index
   * @param cardIndex the index to be played in the hand
   */
  def play(cardIndex: Int): Unit

  /**
   * Plays a card from hand according to a specific card
   * @param card the card to be playes
   */
  def play(card: Card): Unit
  
  /** Steals a card from the player's deck */
  def steal(): Unit

  /**
   * Sets the player's gems to a specific amount
   * @param newGems the new amount of gems 
   */
  def setGems(newGems: Int): Unit
}
