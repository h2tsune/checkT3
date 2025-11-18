package card.weather

import board.{Board, BoardSection}
import card.ACard

/**
 * An abstract base class for all weather cards
 * @param name the name of the card
 */
abstract class WeatherCard(name:String) extends ACard(name) {

  /**
   * Activates the weather card's specific effect on the entire board.
   * @param board the main Board instance
   */
  def activate(board: Board): Unit

  /**
   * places this card onto  a BoardSection using double dispatch
   * @param boardSection the BoardSection this card is being placed on
   */
  override def place(boardSection: BoardSection): Unit = boardSection.placeWeatherCard(this)

  /**
   * Overrides the base Card method to identify this card as a WeatherCard
   * @return 'true' if weather card, 'false' otherwise (default)
   */
  override def isWeatherCard: Boolean = true
}
