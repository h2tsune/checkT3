package card
import deck.Deck
import munit.FunSuite
import card.unit.{MeleeCard, RangedCard}

/**
 * Test suite for `Deck` class.
 *
 * Tests deck initialization, card addition, card drawing functionality
 * (including FIFO ordering), exception handling, and equality checking
 * for deck instances.
 */
class DeckTest extends FunSuite {

  /** Test deck instance */
  var deck: Deck = _

  /**
   * Sets up test fixtures before each test.
   *
   * Initializes an empty deck to ensure each test starts with
   * a clean state.
   */
  override def beforeEach(context:  DeckTest.this.BeforeEach): Unit = {
    deck =  Deck()
  }

  /**
   * Tests that a ly created deck is empty.
   *
   * Verifies that the initial deck size is 0.
   */
  test("Deck initially empty") {
    assertEquals(deck.getLength, 0)
  }

  /**
   * Tests that cards can be added to the deck and drawn.
   *
   * Verifies that 'place' increases deck size and that the
   * placed card can be retrieved via `drawCard`.
   */
  test("Deck addCard") {
    val testCard =  MeleeCard()
    deck.place(testCard)
    assertEquals(deck.getLength, 1)
    assertEquals(deck.drawCard(), testCard)
  }

  /**
   * Tests that drawing from an empty deck throws an exception.
   *
   * Verifies that attempting to draw from an empty deck throws
   * a `NoSuchElementException`.
   */
  test("Deck drawCard - from empty deck throws exception") {
    intercept[NoSuchElementException] {
      deck.drawCard()
    }
  }

  /**
   * Tests that drawing a card reduces the deck size and returns the first card.
   *
   * Verifies FIFO (first-in-first-out) behavior: the first card added
   * is the first card drawn, and drawing removes the card from the deck.
   */
  test("Deck drawCard - reduces deck size") {
    val testCard1 =  MeleeCard()
    val testCard2 =  MeleeCard()
    deck.place(testCard1)
    deck.place(testCard2)
    assertEquals(deck.getLength, 2)
    val drawnCard = deck.drawCard()
    assertEquals(drawnCard, testCard1)
    assertEquals(deck.getLength, 1)
  }

  /**
   * Tests that decks with the same cards in the same order are equal.
   *
   * Verifies that the `equals` method considers both card content
   * and ordering.
   */
  test("Deck equals - same decks are equal") {
    val deck2 =  Deck()
    val testCard1 =  MeleeCard()
    val testCard2 =  MeleeCard()
    deck.place(testCard1)
    deck.place(testCard2)
    deck2.place(testCard1)
    deck2.place(testCard2)
    assertEquals(deck, deck2)
  }

  /**
   * Tests that decks with different cards are not equal.
   *
   * Verifies that decks containing different card types are
   * not considered equal.
   */
  test("Deck equals - different decks are not equal") {
    val deck2 =  Deck()
    val testCard1 =  MeleeCard()
    val testCard2 =  RangedCard()
    deck.place(testCard1)
    deck2.place(testCard2)
    assertNotEquals(deck, deck2)
  }

  /**
   * Tests that decks are not equal to non-deck objects.
   *
   * Verifies that the `equals` method correctly handles comparison
   * with objects of different types.
   */
  test("Deck equals - different types are not equal") {
    val notADeck = "I am not a deck"
    assertEquals(deck.equals(notADeck), false)
  }

}