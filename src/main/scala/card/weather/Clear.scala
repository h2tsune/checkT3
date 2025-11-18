package card.weather
import board.Board

/**
 * Represents the Clear weather card
 * Removes all other weather effects from the board
 * @param name the name of the card
 */
class Clear(name:String) extends WeatherCard(name){

  /**
   * Auxiliary constructor, creates a Clear card with the default name "Clear"
   */
  def this() = {
    this("Clear")
  }

  /**
   * Activates the Clear effect on the entire board
   * It retrieves all cards from the player's and opponent's cards
   * and calls 'receiveClear' method on each one
   *
   * @param board the main Board instance
   */
  override def activate(board: Board): Unit = {
    for (card <- board.getPlayerSection.getCards) {
      card.receiveClear()
    }
    for (card <- board.getOpponentSection.getCards) {
      card.receiveClear()
    }
  }
}