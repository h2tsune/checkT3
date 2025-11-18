package card

/**
 * An abstract base class that provides default implementations for Card trait
 * Handles getName, an equals and a compare method
 * 
 * @param name the name of the card
 */
abstract class ACard(val name: String) extends Card{

  /**
   * Gets the name of the card
   *  @return the card's name as a String
   */
  def getName: String = name

  /**
   * Checks for equality with another object, two cards are equal
   * if they are a Card and have the same name
   * @param o the object to compare with
   * @return 'true' if o is a match, 'false' otherwise
   */
  override def equals(o: Any): Boolean = o match
    case that: Card => this.getName == that.getName
    case _ => false

  /**
   * Compares this card to another card cased on their names
   * @param that the card to compare against
   * @return an integer representing the sort order (negative, zero or positive)
   */
  def compare(that: Card): Int = {
    this.getName.compare(that.getName)
  }
}
