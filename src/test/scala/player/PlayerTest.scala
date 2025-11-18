package player
import board.{BoardSection}
import munit.FunSuite
import deck.Deck
import hand.Hand
import card.unit.MeleeCard

/**
 * Test suite for `Player` class.
 *
 * Tests player initialization with different board sections,
 * property access (name, gems, deck, hand, board section), card drawing from
 * deck to hand, card playing from hand to board, and gem management with
 * bounds checking.
 */
class PlayerTest extends FunSuite {

  /** Test board section instance */
  var section: BoardSection = _

  /** Test player instance */
  var player: Player = _

  /**
   * Sets up test fixtures before each test.
   *
   * Initializes a player with a Blue board section to provide a consistent
   * starting state for testing.
   */
  override def beforeEach(context: PlayerTest.this.BeforeEach): Unit = {
    section = BoardSection()
    player = Player("TestPlayer", section)
  }

  /**
   * Tests that the player's name is correctly initialized.
   *
   * Verifies that the name passed to the constructor is accessible
   * via `getName`.
   */
  test("Player Name") {
    assertEquals(player.getName, "TestPlayer")
  }

  /**
   * Tests that the player starts with 100 gems.
   *
   * Verifies the default gem (HP) initialization value.
   */
  test("Player gems") {
    assertEquals(player.getGems, 100)
  }

  /**
   * Tests that the player's board section is correctly assigned.
   *
   * Verifies that the board section passed to the constructor is
   * accessible via 'getSection'.
   */
  test("Player section") {
    assertEquals(player.getSection, section)
  }

  /**
   * Verifies that players can be assigned to a BoardSection
   */
  test("Player section") {
    val playerSection: BoardSection = BoardSection()
    val player: Player = Player("Miku", playerSection)
    assertEquals(player.getSection, playerSection)
  }

  /**
   * Tests that the player's deck is initialized empty.
   *
   * Verifies that a new player starts with an empty deck.
   */
  test("Player deck") {
    assertEquals(player.getDeck, Deck())
  }

  /**
   * Tests that the player's hand is initialized empty.
   *
   * Verifies that a new player starts with an empty hand.
   */
  test("Player hand") {
    assertEquals(player.getHand, Hand())
  }

  /**
   * Tests that drawing a card moves it from deck to hand.
   *
   * Verifies that 'steal' removes a card from the deck and adds
   * it to the hand.
   */
  test("Player draw card") {
    val testCard = MeleeCard()
    player.getDeck.place(testCard)
    player.steal()
    assertEquals(player.getHand.getCard(0), testCard)
  }

  /**
   * Tests that playing a card from hand places it on the board section.
   *
   * Verifies that `play` by index retrieves a card from the hand
   * and places it on the player's board section.
   */
  test("Player play card - melee card") {
    val testCard = MeleeCard()
    player.getDeck.place(testCard)
    player.steal()
    player.play(0)
    assertEquals(section.getCards.contains(testCard), true)
  }

  /**
   * Tests that a player's gems count can be changed.
   *
   * Verifies that `setGems` successfully updates the player's gem count.
   */
  test("Player setGems") {
    val initialGems = player.getGems
    player.setGems(initialGems - 10)
    assertEquals(player.getGems, initialGems - 10)
  }

  /**
   * Tests that a player cannot have less than zero gems.
   *
   * Verifies that `setGems` enforces a minimum value of 0, preventing
   * negative gem counts.
   */
  test("Player setGems below zero") {
    player.setGems(-200)
    assertEquals(player.getGems, 0)
  }
}
