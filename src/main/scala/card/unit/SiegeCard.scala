package card.unit

import board.BoardSection

/**
 * Represents a Siege unit card
 * @param name the name of the card
 * @param strength the base strength of the card
 * @param ability an optional ability the card possesses
 */
class SiegeCard(name:String, strength: Int, ability: Option[Ability]) extends AUnitCard(name, strength, ability) {

  /**
   * Auxiliary constructor, creates a SiegeCard with specific strength,
   * default name "Siege" and no ability
   * @param strength this card's base strength
   */
  def this(strength: Int) = {
    this("Siege", strength, None)
  }

  /**
   * Auxiliary constructor, creates a SiegeCard with default name "Siege",
   * default strength 7 and no ability
   */
  def this() = {
    this("Siege", 7, None)
  }

  /**
   * Auxiliary constructor, creates a SiegeCard with specific ability,
   * default name "Siege" and default strength 7
   * @param ability this card's ability
   */
  def this(ability: Ability) = {
    this("Siege", 7, Some(ability))
  }

  /**
   * Places this card onto a BoardSection using double dispatch
   * @param boardSection the BoardSection to place this card on
   */
  override def place(boardSection: BoardSection): Unit = boardSection.placeSiegeCard(this)

  /**
   * Defines the card's reaction to the Rain weather effect
   * The card's strength is set to 1
   */
  override def receiveRain(): Unit = {
    setStrength(1)
  }
  
}
