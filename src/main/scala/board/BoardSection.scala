package board
import board.zone.{MeleeZone, RangedZone, SiegeZone, WeatherZone}
import card.unit.{MeleeCard, RangedCard, SiegeCard}
import card.weather.WeatherCard
import card.{ACardArray, Card}
import scala.collection.mutable.ArrayBuffer

/**
 * Represents one player's side of the board
 * Contains three combar zones (Melee, Ranged, Siege)
 * Responsible for routing cards to their correct zones when played
 */
class BoardSection extends ACardArray {

  /** The zone for Siege cards */
  private val siegeZone: SiegeZone = SiegeZone()
  /** The zone for Melee cards */
  private val meleeZone: MeleeZone = MeleeZone()
  /** The zone for Ranged cards */
  private val rangedZone: RangedZone = RangedZone()

  /** A reference to the parent Board, set by 'setBoard' */
  private var playableBoard: Option[Board] = None

  /**
   * Gets the Melee zone of this board section.
   * @return the MeleeZone
   */
  def getMeleeZone: MeleeZone = meleeZone

  /**
   * Gets the Ranged zone of this board section.
   * @return the RangedZone
   */
  def getRangedZone: RangedZone = rangedZone

  /**
   * Gets the Siege zone of this board section.
   * @return the SiegeZone
   */
  def getSiegeZone: SiegeZone = siegeZone

  /**
   * Gets the shared Weather zone from the parent Board
   * @return the WeatherZone
   * @throws IllegalStateException if the board has not been set
   */
  def getWeatherZone: WeatherZone = {
    playableBoard.getOrElse(throw IllegalStateException("Board not assigned")).getWeatherZone
  }

  /**
   * Sets the reference to the parent Board
   * Used for dependency injection
   * @param b the parent Board
   */
  def setBoard(b: Board): Unit = {
    playableBoard = Some(b)
  }

  /**
   * Gets the parent Board
   * @return the Board
   * @throws IllegalStateException if the board reference has not been set
   */
  private def getBoard: Board = playableBoard.getOrElse(throw IllegalStateException("Board not assigned"))

  /**
   * Handles the placement of a WeatherCard
   * They're placed in the shared WeatherZone on the main board, their ability is immediately activated
   * @param card the WeatherCard to place
   */
  def placeWeatherCard(card: WeatherCard): Unit = {
    val board = getBoard
    board.getWeatherZone.place(card)
    card.activate(board)
  }

  /**
   * Handles the placement of a MeleeCard
   * The card is placed into this section's MeleeZone
   * @param card the MeleeCard to place
   */
  def placeMeleeCard(card: MeleeCard): Unit = meleeZone.place(card)

  /**
   * Handles the placement of a RangedCard
   * The card is placed into this section's RangedZone
   *
   * @param card the RangedCard to place
   */
  def placeRangedCard(card: RangedCard): Unit = rangedZone.place(card)

  /**
   * Handles the placement of a SiegeCard
   * The card is placed into this section's SiegeZone
   *
   * @param card the SiegeCard to place
   */ 
  def placeSiegeCard(card: SiegeCard): Unit = siegeZone.place(card)

  /**
   * Overrides the default 'place' method to use double dispatch
   * @param card the Card being played
   */
  override def place(card: Card): Unit = card.place(this)

  /**
   * Gets all unit cards currently in this board section
   * Does not include cards from WeatherZone
   * @return an ArrayBuffer containing all cards from the three combat zones
   */
  override def getCards: ArrayBuffer[Card] = {
    val allCards: ArrayBuffer[Card] = ArrayBuffer()
    allCards.appendAll(siegeZone.getCards)
    allCards.appendAll(meleeZone.getCards)
    allCards.appendAll(rangedZone.getCards)
    allCards
  }

  /**
   * Calculates the total strength of all unit cards in this board section
   * @return the total strength as an Int
   */
  def boardSectionStr(): Int = getCards.map(_.getStrength).sum
}
