package card.unit
import board.zone.BoardZone

/**
 * Represents the TightBond ability 
 * doubles the strength of all cards (itself included) in the zone
 * that share the same name, but only if there is at least one other card with
 * that name
 */
class TightBond extends Ability {
  /**
   * Activates the Tight Bond effect
   * First it scans the zone to see if any other card share its name
   * If there's a match, then it iterates over all cards in the zona calling 'receiveTightBond' on them
   * @param self the TUnitCard that possesses this ability
   * @param zone where the card has been placed
   */
  override def activate(self: TUnitCard, zone: BoardZone): Unit = {
    val cardsToCheck = zone.getCards
    var foundMatch = false
    for (card <- cardsToCheck) {
      if (card != self && card.getName == self.getName) {
        foundMatch = true
      }
    }
    if (foundMatch){
      for (card <- cardsToCheck) {
        card.receiveTightBond(self)
      }
    }
  }
}
