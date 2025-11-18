package card.unit

import board.zone.BoardZone
import card.Card

/**
 * A trait defining the core interface for all unit cards
 * Adds behavior specific to units, such as strength modifiers, and reactions
 */
trait TUnitCard extends Card {

  /**
   * Gets the current strength of the unit
   * @return the card's current strength
   */
  override def getStrength: Int

  /**
   * Checks for equality with another object
   * @param o the object to compare with
   * @return 'true' if equal, 'false' otherwise
   */
  def equals(o: Any): Boolean

  /**
   * Compares this card with another
   * @param that the card to compare against
   * @return an integer representing the sort order (negative, zero or positive)
   */
  def compare(that: Card): Int

  /**
   * Sets the unit's current strength to a specific value
   * @param newStrength the new strength value
   */
  def setStrength(newStrength: Int): Unit

  /**
   * Increases the unit's current strength by a given amount
   * @param amount the amount to increase
   */
  def increaseStrength(amount: Int): Unit

  /**
   * Decreases the unit's current strength by a given amount
   * @param amount the amount to decrease
   */
  def decreaseStrength(amount:Int): Unit

  /**
   * Activates the card's ability
   * @param zone the BoardZone this card was placed in
   */
  override def activateAbility(zone: BoardZone): Unit

  /**
   * Defines this card reaction to a MoralBoost ability
   * @param source the Card that triggered the ability
   */
  override def receiveMoralBoost(source: Card): Unit

  /**
   * Defines this card reaction to a TightBond ability
   * @param source the Card that triggered the ability
   */
  override def receiveTightBond(source: Card): Unit

  /** Defines this card's reaction to the Frost weather effect */
  override def receiveFrost(): Unit

  /** Defines this card's reaction to the Fog weather effect */
  override def receiveFog(): Unit

  /** Defines this card's reaction to the Rain weather effect */
  override def receiveRain(): Unit

  /** Defines this card's reaction to the Clear weather effect */
  override def receiveClear(): Unit
}
