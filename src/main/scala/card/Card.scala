package card
import board.BoardSection
import board.zone.BoardZone

/**
 * A trait defining the common interface for all cards in the game
 * Ensures minimum set of behavior for all cards, it extends Ordered[Card] to
 * allow cards to be compared and sorted
 */
trait Card extends Ordered[Card] {
  
  /** Gets the name of the card
   * @return the card's name as a String
   */
  def getName: String

  /**
   * Gets the strength of the card
   * Unit Cards will override this, Weather Cards default to 0
   * @return the strength of the card, defaulting to 0
   */
  def getStrength: Int = 0

  /**
   * Checks if the card is a weather card
   * This is used for AI logic, Weather Cards override with 'true'
   * @return 'true' if weather card, 'false' otherwise (default)
   */
  def isWeatherCard: Boolean = false

  /**
   * Compares this card to another card
   * Required by 'Ordered[Card'
   * @param that the card to compare against
   * @return an integer representing the sort order (negative, zero or positive)
   */
  def compare(that: Card): Int

  /**
   * Defines the logic for placing the card onto a board section
   * Uses double dispatch
   * @param boardSection the BoardSection this card is being placed on
   */
  def place(boardSection: BoardSection): Unit

  /**
   * Activates the card's special ability
   * @param zone
   */
  def activateAbility(zone: BoardZone): Unit = {}

  /**
   * Defines the reaction upon receiving MoralBoost effect
   * @param source the Card that triggered the ability
   */
  def receiveMoralBoost(source: Card): Unit = {}

  /**
   * Defines the reaction upon receiving TightBond effect
   * @param source the Card that triggered the ability
   */
  def receiveTightBond(source: Card): Unit = {}

  /**
   * Defines the reaction upon receiving Frost weather
   */
  def receiveFrost(): Unit = {}

  /**
   * Defines the reaction upon receiving Frost weather
   */
  def receiveFog(): Unit = {}

  /**
   * Defines the reaction upon receiving Frost weather
   */
  def receiveRain(): Unit = {}

  /**
   * Defines the reaction upon receiving Frost weather
   */
  def receiveClear(): Unit = {}
}
