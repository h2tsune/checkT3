package card.weather
import board.Board

/**
 * Represents the Fog weather card, affects RangedZone 
 * @param name the name of the card
 */
class Fog(name:String) extends WeatherCard(name) {

  /**
   * Auxiliary constructor, creates a Fog card with the default name "Fog"
   */
  def this() = {
    this("Fog")
  }

  /**
   * Activates the fog effect on the entire board
   * It retrieves all cards from the player's and opponent's RangedZone
   * and calls 'receiveFog' method on each one
   *
   * @param board the main Board instance
   */
  override def activate(board: Board): Unit = {
    val rangedCards = board.getPlayerSection.getRangedZone.getCards
    val rangedCards1 = board.getOpponentSection.getRangedZone.getCards
    for (card <- rangedCards) card.receiveFog()
    for (card <- rangedCards1) card.receiveFog()

  }
}
