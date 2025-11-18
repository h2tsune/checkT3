package card.unit

import board.BoardSection

/**
 * Represents a Ranged unit card
 * @param name the name of the card
 * @param strength the base strength of the card
 * @param ability an optional ability the card possesses
 */
class RangedCard(name:String, strength: Int, ability: Option[Ability]) extends AUnitCard(name, strength, ability) {

  /**
   * Auxiliary constructor, creates a RangedCard with custom strength,
   * default name "Ranged" and no ability
   * @param strength the base strength
   */
  def this(strength: Int) = {
    this("Ranged", strength, None)
  }

  /**
   * Auxiliary constructor, creates a RangedCard with default name "Ranged",
   * default strength 3 and no ability
   */
  def this() = {
    this("Ranged", 3, None)
  }

  /**
   * Auxiliary constructor, creates a RangedCard with default name "Ranged",
   * default strength 3 and a specific ability
   * @param ability the Ability to assign to this card
   */
  def this(ability: Ability) = {
    this("Ranged", 3, Some(ability))
  }

  /**
   * Places this card onto a BoardSection using double dispatch
   * @param boardSection the BoardSection to place this card on
   */
  override def place(boardSection: BoardSection): Unit = boardSection.placeRangedCard(this)

  /**
   * Defines the card's reaction to the Fog weather effect
   * The card's strength is set to 1
   */
  override def receiveFog(): Unit = {
    setStrength(1)
  }
  
}
