package card.weather
import board.Board

/**
 * Represents the Rain weather card, affects SiegeZone 
 * @param name the name of the card
 */
class Rain(name:String) extends WeatherCard(name) {

  /**
   * Auxiliary constructor, creates a Rain card with the default name "Rain"
   */
  def this() = {
    this("Rain")
  }

  /**
   * Activates the Rain effect on the entire board
   * It retrieves all cards from the player's and opponent's SiegeZone
   * and calls 'receiveRain' method on each one
   * @param board the main Board instance
   */
  override def activate(board: Board): Unit = {
    val siegeCards = board.getPlayerSection.getSiegeZone.getCards
    val siegeCards1 = board.getOpponentSection.getSiegeZone.getCards
    for (card <- siegeCards) card.receiveRain()
    for (card <- siegeCards1) card.receiveRain()
  }
}
