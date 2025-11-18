package board
import board.zone.WeatherZone

/**
 * Represents the entire game board.
 *
 * Contains two BoardSections, one for the player and one for the opponent
 * Holds a single shared WeatherZone that affects both sections
 *
 * @param playerSection the BoardSection that belongs to the player
 * @param opponentSection the BoardSection that belongs to the opponent
 */
class Board(private val playerSection: BoardSection, private val opponentSection: BoardSection) {

  /**
   * The shared weather zone for the entire board
   */
  private val weatherZone: WeatherZone = WeatherZone()

  // pass a reference of this board instance to each board section
  playerSection.setBoard(this)
  opponentSection.setBoard(this)

  /**
   * Gets the player's board section
   * @return the BoardSection for the player
   */
  def getPlayerSection: BoardSection = playerSection

  /**
   * Gets the opponent's board section
   * @return the BoardSection for the opponent
   */
  def getOpponentSection: BoardSection = opponentSection

  /**
   * Gets the shared weather zone for the board
   * @return the WeatherZone instance
   */
  def getWeatherZone: WeatherZone = weatherZone
}