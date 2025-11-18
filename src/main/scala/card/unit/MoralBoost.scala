package card.unit
import board.zone.BoardZone

/**
 * Represents the Moral Boost ability
 * This ability increases the strength of other cards in the same zone
 */
class MoralBoost extends Ability {
  /**
   * Activates the MoralBoost effect
   * Iterates over all cards in the specified zone
   * and calls 'receiveMoralBoost' method on each of them
   * @param self the TUnitCard that possesses this ability
   * @param zone where the card has been placed
   */
  override def activate(self: TUnitCard, zone: BoardZone): Unit = {
    val cardsToModify = zone.getCards
    for (card <- cardsToModify){
      card.receiveMoralBoost(self)
    }
  }
}
