package card
import card.weather.{Fog, Frost, Rain, WeatherCard}
import munit.FunSuite

/**
 * Test suite for Card functionality.
 *
 * Tests basic card operations including name retrieval, comparison/sorting,
 * and equality checking for card instances. Uses `WeatherCard` as the concrete
 * implementation for testing the abstract card behavior.
 */
class CardTest extends FunSuite {
  /**
   * Tests that card name can be retrieved correctly.
   *
   * Verifies that the `getName` method returns the name passed to the
   * card constructor.
   */
  test("Card getName") {
    val card = Fog("Fog")
    assertEquals(card.getName, "Fog")
  }

  /**
   * Tests that cards are sorted alphabetically by name.
   *
   * Verifies that the `Ordered` trait implementation sorts cards
   * lexicographically by their names (Fog, Frost, Rain).
   */
  test("Card compare - sorted by name") {
    val cardA = Fog("Fog")
    val cardB = Rain("Rain")
    val cardC = Frost("Frost")

    val cards = List(cardB, cardC, cardA)
    val sortedCards = cards.sorted()

    assertEquals(sortedCards, List(cardA, cardC, cardB))
  }

  /**
   * Tests that cards with different names are not equal.
   *
   * Verifies that the `equals` method correctly distinguishes between
   * cards with different names.
   */
  test("Card equals - cards with different name are not equal") {
    val cardA =  Fog("Fog")
    val cardB =  Frost("Rain")

    assert(!cardA.equals(cardB))
  }

  /**
   * Tests that a card is equal to itself.
   *
   * Verifies reflexivity of the 'equals' method.
   */
  test("Card equals - card compared to itself is equal") {
    val card =  Fog("Fog")

    assertEquals(card, card)
  }

  /**
   * Tests that cards with the same name are equal.
   *
   * Verifies that two different card instances with identical names
   * are considered equal.
   */
  test("Card equals - cards with same name are equal") {
    val cardA =  Fog("Fog")
    val cardB =  Fog("Fog")

    assertEquals(cardA, cardB)
  }

  /**
   * Tests that cards are not equal to non-card objects.
   *
   * Verifies that the `equals` method correctly handles comparison
   * with objects of different types.
   */
  test("Card equals - different types are not equal") {
    val cardA =  Fog("Fog")
    val nonCard = "Not a card"

    assertEquals(cardA.equals(nonCard), false)
  }
}
