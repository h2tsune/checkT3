package card.weather
import board.Board

/**
 * Represents the Frost weather card, affects MeleeZone 
 * @param name the name of the card
 */
class Frost(name:String) extends WeatherCard(name) {

  /**
   * Auxiliary constructor, creates a Frost card with the default name "Rain"
   */
  def this() = { 
    this("Frost")
  }

  /**
   * Activates the frost effect on the entire board
   * It retrieves all cards from the player's and opponent's MeleeZone
   * and calls 'receiveFrost' method on each one
   *
   * @param board the main Board instance
   */
  override def activate(board: Board): Unit = {
    val meleeCards = board.getPlayerSection.getMeleeZone.getCards
    val meleeCards1 = board.getOpponentSection.getMeleeZone.getCards
    for (card <- meleeCards) card.receiveFrost()
    for (card <- meleeCards1) card.receiveFrost()
  }
}
