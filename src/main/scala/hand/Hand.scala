package hand
import card.ACardArray

/**
 * A hand of cards, can check equality with another
 */
class Hand extends ACardArray{
  /**
   * * Checks for equality with another object, they have to have the same cards, and be a Hand
   * @param o the other object
   * @return 'true' if equal, 'false' otherwise
   */
  override def equals(o: Any): Boolean = {
    o match {
      case that: Hand => this.cards == that.cards
      case _ => false
    }
  }
}
