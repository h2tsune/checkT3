package card
import scala.collection.mutable.ArrayBuffer
import scala.util.Random

/**
 * An abstract base class representing a collection of cards
 * This class uses a mutable ArrayBuffer
 */
abstract class ACardArray {

  /**
   * The internal, mutable collection of cards
   */
  protected val cards: ArrayBuffer[Card] = ArrayBuffer()

  /**
   * Adds a card to this collection, appends the card to the end by default
   * @param card the card to be added
   */
  def place(card: Card): Unit = {
    cards.append(card)
  }

  /**
   * Returns the internal collection of cards
   * @return the ArrayBuffer containing all cards
   */
  def getCards: ArrayBuffer[Card] = {
    cards
  }

  /**
   * Retrieves a card from a specific position in the collection
   * @param index the index of the card to retrieve
   * @return the Card at the specified index
   * @throws IndexOutOfBoundsException if index is negative or greater or equal than the length of the collection
   */
  def getCard(index: Int): Card = {
    if (index < 0 || index >= cards.length) {
      throw IndexOutOfBoundsException(s"Index $index is out of bounds for hand of size ${cards.length}")
    }
    cards(index)
  }

  /**
   * Returns the total number of cards currently in this collection
   * @return the size of the card collection
   */
  def getLength: Int = cards.length

  /**
   * Removes a specific card instance from the collection
   * @param card the card instance to remove
   */
  def remove(card: Card): Unit = {
    cards -= card
  }

  /**
   * Randomly shuffles the cards in this collection
   */
  protected def shuffle(): Unit = {
    Random.shuffle(this.cards)
  }

  /**
   * Draws a card from the collection
   * @return the card that was removed
   * @throws NoSuchElementException if the collection is empty
   */
  def drawCard(): Card = {
    if (cards.isEmpty) throw new NoSuchElementException("Cannot draw a card from an empty deck")
    cards.remove(0)
  }

}
