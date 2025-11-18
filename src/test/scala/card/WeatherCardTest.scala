package card
import card.weather.{Fog, Frost, Rain}
import munit.FunSuite

/**
 * Test suite for `WeatherCard` class.
 *
 * Tests weather card instantiation and name assignment for various
 * weather effect types.
 */
class WeatherCardTest extends FunSuite {
  /**
   * Tests that weather cards are instantiated with the correct name.
   *
   * Verifies that different weather card types (Frost, Rain, Fog) are
   * correctly created with their specified names accessible through
   * the `name` field.
   */
  test("WeatherCard should be instantiated with correct name") {
    val frostCard = Frost("Frost")
    assertEquals(frostCard.name, "Frost")

    val rainCard = Rain("Rain")
    assertEquals(rainCard.name, "Rain")

    val fogCard = Fog("Fog")
    assertEquals(fogCard.name, "Fog")
  }
}
