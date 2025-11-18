package card
import card.unit.{MeleeCard, RangedCard, SiegeCard}
import card.weather.{Fog, WeatherCard}
import munit.FunSuite

/**
 * Test suite for `CardGameUnit` and its subclasses.
 *
 * Tests game unit card comparison (by name and power), sorting behavior,
 * equality checking, and power modification functionality for unit cards.
 * Tests cover all three unit types: melee, ranged, and siege.
 */
class UnitCardTest extends FunSuite {

  /** Test ranged card instance */
  var ranged: RangedCard = _

  /** Test melee card instance */
  var melee: MeleeCard = _

  /** Test siege card instance */
  var siege: SiegeCard = _

  /**
   * Sets up test fixtures before each test.
   *
   * Initializes default instances of ranged, melee, and siege cards
   * with their default power values (3, 5, and 7 respectively).
   */
  override def beforeEach(context: UnitCardTest.this.BeforeEach): Unit = {
    ranged = RangedCard()
    melee = MeleeCard()
    siege = SiegeCard()


    /**
     * Tests that game units are sorted alphabetically by name.
     *
     * Verifies that units sort lexicographically: Melee, Ranged, Siege.
     */
    test("GameUnit compare - sorted by name") {
      val units = List(siege, melee, ranged)
      val sortedUnits = units.sorted()
      assertEquals(sortedUnits, List(melee, ranged, siege))
    }

    /**
     * Tests that game units with the same name are sorted by power value.
     *
     * Verifies that when names are identical, units sort by ascending power:
     * power 3, then 5, then 7.
     */
    test("GameUnit compare - sorted by power") {
      val melee2 = MeleeCard(7)
      val melee3 = MeleeCard(3)
      val units = List(melee2, melee3, melee)
      val sortedUnits = units.sorted()
      assertEquals(sortedUnits, List(melee3, melee, melee2))
    }

    /**
     * Tests that game units are sorted by name when compared to non-game-unit cards.
     *
     * Verifies that "Melee" comes after "Fog" alphabetically when comparing
     * a game unit to a weather card.
     */
    test("GameUnit compare - sorted by name when compared to other cards") {
      val otherCard: Card = Fog("Fog")
      assert(melee > otherCard)
    }

    /**
     * Tests that units with different power values are not equal.
     *
     * Verifies that equality considers both name and power, so two melee
     * cards with different power values are not equal.
     */
    test("GameUnit equals - units with different power are not equal") {
      val anotherMelee = MeleeCard(7)
      assert(!melee.equals(anotherMelee))
    }

    /**
     * Tests that a unit is equal to itself.
     *
     * Verifies reflexivity of the 'equals' method.
     */
    test("GameUnit equals - unit compared to itself is equal") {
      assertEquals(ranged, ranged)
    }

    /**
     * Tests that units with the same name and power are equal.
     *
     * Verifies that two ranged cards with default power (3) are
     * considered equal.
     */
    test("GameUnit equals - units with same name and power are equal") {
      val anotherRanged = RangedCard()
      assertEquals(ranged, anotherRanged)
    }

    /**
     * Tests that units are not equal to non-unit objects.
     *
     * Verifies that the `equals` method correctly handles comparison
     * with objects of different types.
     */
    test("GameUnit equals - different types are not equal") {
      val nonUnit = "Not a unit"
      assertEquals(siege.equals(nonUnit), false)
    }

    /**
     * Tests that game units can gain power using `setPower`.
     *
     * Verifies that calling `setPower` with a higher value increases
     * the unit's power.
     */
    test("GameUnit setPower - units can gain power") {
      val initialPower = melee.getStrength
      melee.setStrength(initialPower + 3)
      assertEquals(melee.getStrength, initialPower + 3)
    }

    /**
     * Tests that game units can lose power using `setPower`.
     *
     * Verifies that calling `setPower` with a lower value decreases
     * the unit's power.
     */
    test("GameUnit setPower - units can lose power") {
      val initialPower = siege.getStrength
      siege.setStrength(initialPower - 2)
      assertEquals(siege.getStrength, initialPower - 2)
    }

    /**
     * Tests that game units can increase power using `increasePower`.
     *
     * Verifies that the convenience method `increasePower` correctly
     * adds to the current power value.
     */
    test("GameUnit increasePower - units can increase power") {
      val initialPower = ranged.getStrength
      ranged.increaseStrength(4)
      assertEquals(ranged.getStrength, initialPower + 4)
    }

    /**
     * Tests that game units can decrease power using `decreasePower`.
     *
     * Verifies that the convenience method `decreasePower` correctly
     * subtracts from the current power value.
     */
    test("GameUnit decreasePower - units can decrease power") {
      val initialPower = melee.getStrength
      melee.decreaseStrength(2)
      assertEquals(melee.getStrength, initialPower - 2)
    }

  }
}