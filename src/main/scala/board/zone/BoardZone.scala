package board.zone
import card.{ACardArray, Card}

/**
 * Abstract base class for a zone on the board that holds cards.
 * Can place cards in the zone
 */
abstract class BoardZone extends ACardArray {

  /**
   * Places a card into this zone and immediately activates its ability
   * Overrides 'place' method from ACardArray
   *
   * @param card the Card to be placed
   */
  override def place(card: Card): Unit = {
    super.place(card) // add the card to the array, defined in ACardArray
    card.activateAbility(this)
  }
}
