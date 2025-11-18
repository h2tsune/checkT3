package board
import munit.FunSuite
import player.Player
import card.unit.{MeleeCard, RangedCard, SiegeCard}
import card.weather.{Fog, WeatherCard}

/**
 * Test suite for `BoardSection` class.
 *
 * Tests card placement functionality for different card types (melee, ranged, siege, weather)
 * and validates that cards are correctly routed to their appropriate zones through the
 * double dispatch (Visitor pattern) mechanism.
 */
class BoardSectionTest extends FunSuite {

  /** Test player instance */
  var player: Player = _

  /** Test melee card instance */
  var melee: MeleeCard = _

  /** Test ranged card instance */
  var ranged: RangedCard = _

  /** Test siege card instance */
  var siege: SiegeCard = _

  /** Test weather card instance */
  var weather: WeatherCard = _
  
  var side: BoardSection = _

  /**
   * Sets up test fixtures before each test.
   *
   * Initializes a test player and various card types to ensure each test
   * starts with a clean state.
   */
  override def beforeEach(context:  BoardSectionTest.this.BeforeEach): Unit = {
    side = BoardSection()
    val opponentSection = BoardSection()
    val board = Board(side, opponentSection)
    player = Player("TestPlayer", side)
    melee = MeleeCard()
    ranged = RangedCard()
    siege = SiegeCard()
    weather = Fog("Fog")
  }

  /**
   * Tests that melee cards are correctly placed in the melee zone.
   *
   * Verifies that when a player plays a melee card, it ends up in the
   * melee zone of their board Section.
   */
  test("BoardSection placeMeleeCard") {
    player.play(melee)
    assert(player.getSection.getMeleeZone.getCards.contains(melee))
  }

  /**
   * Tests that ranged cards are correctly placed in the ranged zone.
   *
   * Verifies that when a player plays a ranged card, it ends up in the
   * ranged zone of their board Section.
   */
  test("BoardSection placeRangedCard") {
    player.play(ranged)
    assert(player.getSection.getRangedZone.getCards.contains(ranged))
  }

  /**
   * Tests that siege cards are correctly placed in the siege zone.
   *
   * Verifies that when a player plays a siege card, it ends up in the
   * siege zone of their board Section.
   */
  test("BoardSection placeSiegeCard") {
    player.play(siege)
    assert(player.getSection.getSiegeZone.getCards.contains(siege))
  }

  /**
   * Tests that weather cards are correctly placed in the weather zone.
   *
   * Verifies that when a player plays a weather card, it ends up in the
   * weather zone of their board Section.
   */
  test("BoardSection placeWeatherCard") {
    player.play(weather)
    assert(player.getSection.getWeatherZone.getCards.contains(weather))
  }

}
