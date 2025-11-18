package player

import board.BoardSection
import scala.util.Random

/**
 * Represents a computer-controlled AI player
 * Adds AI logic for deciding what card to play or to pass
 * @param name tha player's name
 * @param side the player's assigned BoardSection
 */
class ComputerPlayer(name: String, side: BoardSection) extends Player(name, side) {

  /**
   * Executes the computer player's turn logic.
   * @param oppSection the opponent's BoardSection
   * @return 'true' if AI decides to pass, 'false' if card is played
   */
  def playTurn(oppSection: BoardSection): Boolean = {
    if (getHand.getCards.isEmpty) {
      return true
    }

    val myBoardStr = side.boardSectionStr()
    val myHandStr = handStr()
    val oppBoardStr = oppSection.boardSectionStr()

    if (myBoardStr + myHandStr > oppBoardStr){
      playRandomCard()
      false
    }
    else {
      val playedWeather = playRandomWeatherCard()
      if (playedWeather) {
        false } else {
        true
      }
    }
  }

  /**
   * Private helper to calculate the total strength of all cards in the hand
   * @return the sum of all card strengths in the hand
   */
  private def handStr(): Int = {
    getHand.getCards.map(_.getStrength).sum
  }

  /**
   * Private helper to play a random card from the hand
   * This plays any card (unit or weather)
   */
  private def playRandomCard(): Unit = {
    val allCards = getHand.getCards
    if (allCards.nonEmpty) {
      val cardToPlay = allCards(Random.nextInt(allCards.length))
      play(cardToPlay)
    }
  }

  /**
   * Private helper to play a random *weather* card from the hand
   * @return 'true' if successfully played, 'false' otherwise
   */
  private def playRandomWeatherCard() = {
    val weatherCards = getHand.getCards.filter(_.isWeatherCard)
    if (weatherCards.nonEmpty) {
      val cardToPlay = weatherCards(Random.nextInt(weatherCards.length))
      play(cardToPlay)
      true
    } else {
      false
    }
  }

}
