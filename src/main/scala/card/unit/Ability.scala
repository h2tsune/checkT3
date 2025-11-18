package card.unit
import board.zone.BoardZone

/**
 * A trait representing an ability that can be activated for a unit card
 */
trait Ability {
  /**
   * Activates the ability's effect
   * @param self the TUnitCard that possesses this ability
   * @param zone where the card has been placed
   */
  def activate(self: TUnitCard, zone: BoardZone): Unit
}
