package card
import munit.FunSuite
import card.unit.{MeleeCard, RangedCard, SiegeCard}
import hand.Hand

/**
 * Test suite for `Hand` class.
 *
 * Tests hand initialization, card retrieval by index with bounds checking,
 * card addition, length tracking, and equality checking for hand instances.
 */
class HandTest extends FunSuite {
  /** Test hand instance */
  var hand: Hand = _

  /**
   * Sets up test fixtures before each test.
   *
   * Initializes a hand with three cards (melee, ranged, melee) to
   * provide a consistent starting state for testing.
   */
  override def beforeEach(context:  HandTest.this.BeforeEach): Unit = {
    hand = Hand()
    val card1 = MeleeCard()
    val card2 = RangedCard()
    val card3 = MeleeCard()
    hand.place(card1)
    hand.place(card2)
    hand.place(card3)
  }

  /**
   * Tests that cards can be retrieved by valid index.
   *
   * Verifies that `getCard` returns the correct card at index 2
   * (the third card in the hand).
   */
  test("Hand getCard valid index") {
    val card = hand.getCard(2)
    assertEquals(card, MeleeCard())
  }

  /**
   * Tests that retrieving a card with negative index throws an exception.
   *
   * Verifies that attempting to access a negative index throws
   * an `IndexOutOfBoundsException`.
   */
  test("Hand getCard invalid index - negative") {
    intercept[IndexOutOfBoundsException] {
      hand.getCard(-5)
    }  }

  /**
   * Tests that retrieving a card with index >= length throws an exception.
   *
   * Verifies that attempting to access an index beyond the hand size
   * throws an `IndexOutOfBoundsException`.
   */
  test("Hand getCard invalid index - bigger than length") {
    intercept[IndexOutOfBoundsException] {
      hand.getCard(5)
    }
  }

  /**
   * Tests that cards can be added to the hand.
   *
   * Verifies that `place` appends a card to the end of the hand,
   * and it can be retrieved at the correct index.
   */
  test("Hand addCard") {
    val siegeCard = SiegeCard()
    hand.place(siegeCard)
    assertEquals(hand.getCard(3), siegeCard)
  }

  /**
   * Tests that a newly created hand is empty.
   *
   * Verifies that the initial hand size is 0 when no cards have
   * been added.
   */
  test("Hand initializes empty") {
    val newHand = Hand()
    assertEquals(newHand.getLength, 0)
  }

  /**
   * Tests that the hand correctly reports its size.
   *
   * Verifies that `getLength` returns the correct number of cards
   * in the hand (3 in this test fixture).
   */
  test("Hand getLength") {
    assertEquals(hand.getLength, 3)
  }

  /**
   * Tests that hands with the same cards in the same order are equal.
   *
   * Verifies that the `equals` method considers both card content
   * and ordering when comparing hands.
   */
  test("Hand equality") {
    val anotherHand = Hand()
    anotherHand.place(MeleeCard())
    anotherHand.place(RangedCard())
    anotherHand.place(MeleeCard())
    assertEquals(hand, anotherHand)
  }

  /**
   * Tests that hands with different cards are not equal.
   *
   * Verifies that hands containing different card types are
   * not considered equal.
   */
  test("Hand inequality") {
    val differentHand = Hand()
    differentHand.place(MeleeCard())
    differentHand.place(SiegeCard())
    assertNotEquals(hand, differentHand)
  }

  /**
   * Tests that hands are not equal to non-hand objects.
   *
   * Verifies that the `equals` method correctly handles comparison
   * with objects of different types.
   */
  test("Hand equality with different type") {
    val notAHand = "Not a hand"
    assertEquals(hand.equals(notAHand), false)
  }

}
