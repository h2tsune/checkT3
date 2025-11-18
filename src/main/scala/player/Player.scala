package player
import card.Card
import board.BoardSection
import deck.Deck
import hand.Hand

/**
 * Represents a player in the game, can play cards from hand, steal cards from deck
 * and set its gems to a specific number
 * @param name tha player's name
 * @param side the player's assigned BoardSection
 */
class Player(private val name: String, private val side: BoardSection) extends TPlayer {
  
  /** The player's score, represented as gems, starts at 2 */
  private var gems: Int = 2
  
  /** The player's deck of cards, initialized as a new, default Deck */
  private val deck: Deck = Deck()
  
  /** The player's hand of cards, initialized as a new, empty Hand */
  private val hand: Hand = Hand()

  /** Gets the player's name */
  override def getName: String = name
  
  /** Gets the player's current gem count */
  override def getGems: Int = gems
  
  /** Gets the player's Deck */
  override def getDeck: Deck = deck
  
  /** Gets the player's Hand */
  override def getHand: Hand = hand
  
  /** Gets the player's BoardSection */
  override def getSection: BoardSection = side

  /**
   * Plays a card from hand based on its index
   * @param cardIndex the index to be played in the hand
   */
  override def play(cardIndex: Int): Unit = {
    val card = hand.getCard(cardIndex)
    hand.remove(card)
    side.place(card)
  }

  /**
   * Plays a card from hand based on a specific card
   * @param card the card to be playes
   */
  override def play(card: Card): Unit = {
    hand.remove(card)
    side.place(card)
  }

  /** Steals a card from deck */
  override def steal(): Unit = {
    if (hand.getCards.length < 10) {
      val card = deck.drawCard()
      hand.place(card)
    }
  }

  /**
   * Sets the amount of gems the player has to a specific amount, can't be negative
   * @param newGems the new amount of gems 
   */
  override def setGems(newGems: Int): Unit = {
    this.gems = math.max(0, newGems)
  }
}



