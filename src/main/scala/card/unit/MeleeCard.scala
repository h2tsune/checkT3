package card.unit
import board.BoardSection

/**
 * Represents a Melee unit card
 * @param name the name of the card
 * @param strength the base strength of the card
 * @param ability an optional ability the card possesses
 */
class MeleeCard(name: String, strength: Int, ability: Option[Ability]) extends AUnitCard(name, strength, ability){

  /**
   * Auxiliary constructor, creates a MeleeCard with custom strength, default name "Melee" and no ability
   * @param strength the base strength
   */
  def this(strength: Int) = {
    this("Melee", strength, None)
  }

  /**
   * Auxiliary constructor, creates a MeleeCard with default name "Melee", default strength 5 and no ability 
   */
  def this() = {
    this("Melee", 5, None)
  }

  /**
   * Auxiliary constructor, creates a MeleeCard with a specific ability, default name "Melee, and default strength 5
   * @param ability the Ability to assign to this card
   */
  def this(ability: Ability) = {
    this("Melee", 5, Some(ability))
  }

  /**
   * Auxiliary constructor, creates a MeleeCard with a custom name, default strength 5 and no ability
   * @param name the name of the card
   */
  def this(name: String) = {
    this(name, 5, None)
  }

  /**
   * Places this card on a BoardSection using double dispatch
   * @param boardSection the BoardSection to place this card on
   */
  override def place(boardSection: BoardSection): Unit = boardSection.placeMeleeCard(this)

  /**
   * Defines the card's reaction to the Frost weather effect
   * The card's strength is set to 1
   */
  override def receiveFrost(): Unit = {
    setStrength(1)
  }
  
}
