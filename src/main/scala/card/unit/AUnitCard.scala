package card.unit

import board.zone.BoardZone
import card.{ACard, Card}

/**
 * An abstract base class for all unit cards (Melee, Ranged, Siege)
 *
 * @param name the name of the card
 * @param baseStrength the original, unmodified strength of the card
 * @param ability an optional ability the card possesses
 */
abstract class AUnitCard(name: String, private val baseStrength: Int, val ability: Option[Ability] = None) extends ACard(name) with TUnitCard {

  /** The current strength of the card, can be modified */
  private var strength: Int = baseStrength

  /**
   * Auxiliary constructor that assumes no ability
   * @param name the name of the card
   * @param strength the base strength of the card
   */
  def this(name: String, strength: Int) = this(name, strength, None)

  /**
   * Gets the current strength of the card
   * @return the current strength 
   */
  override def getStrength: Int = strength

  /**
   * Checks if this unit card is equal to another object
   * @param o the object to compare with
   * @return 'true' if equal, 'false' if not
   */
  override def equals(o: Any): Boolean = {
    o match {
      case that: AUnitCard => this.getName == that.getName && this.getStrength == that.getStrength
      && this.ability == that.ability
      case that: TUnitCard =>
        this.getName == that.getName && this.getStrength == that.getStrength
      case _ => false
    }
  }

  /**
   * Compares this card with another card, sorted first by name, then strength
   * @param that the Card to compare against
   * @return a negative integer if this card comes before 'that', zero if equivalent and positive if after 'that'
   */
  override def compare(that: Card): Int = {
    that match
      case unit: TUnitCard =>
        val nameComparison = this.getName.compare(unit.getName)
        if (nameComparison != 0) {
          nameComparison
        } else {
          this.getStrength.compare(unit.getStrength)
        }
      case _ => super.compare(that)
  }

  /**
   * Sets the card's current strength to a specific value
   * @param newStrength the new strength value
   */
  override def setStrength(newStrength: Int): Unit = {
    this.strength = newStrength
  }

  /**
   * Increases the card's current strength by a given amount
   * @param amount the amount to add to the strength
   */
  override def increaseStrength(amount: Int): Unit = {
    this.strength += amount
  }

  /**
   * Decreases the card's current strength by a given amount
   * @param amount the amount to substract from the strength
   */
  override def decreaseStrength(amount: Int): Unit = {
    this.strength -= amount
  }

  /**
   * Activates the card's ability if it has one
   * This is called when the card is placed in a BoardZone
   * @param zone the BoardZone this card was placed in
   */
  override def activateAbility(zone: BoardZone): Unit = {
    if (ability.isDefined) {
      ability.get.activate(this, zone)
    }
  }

  /**
   * Defines the card's reaction to a MoralBoost ability
   * The card gains 1 strength, unless this card is the source of the ability
   * @param source the Card that triggered the MoralBoost
   */
  override def receiveMoralBoost(source: Card): Unit = {
    if (this != source) {
      this.increaseStrength(1)
    }
  }

  /**
   * Defines the card's reaction to a TightBond ability
   * If this card has the same name as the source card, it's strength is doubled
   * @param source the Card that triggered the TightBond
   */
  override def receiveTightBond(source: Card): Unit = {
    if (this.getName == source.getName) {
      this.setStrength(this.getStrength * 2)
    }
  }

  /** Defines the card's reaction to Frost weather, empty by default */
  override def receiveFrost(): Unit = {}

  /** Defines the card's reaction to Fog weather, empty by default */
  override def receiveFog(): Unit = {}

  /** Defines the card's reaction to Rain weather, empty by default */
  override def receiveRain(): Unit = {}

  /**
   * Defines the card's reaction to ClearWeather
   * The card's current strength is reset to its original 'baseStrength'
   */
  override def receiveClear(): Unit = {
    setStrength(baseStrength)
  }

}
