package card
import board.{Board, BoardSection}
import card.unit.{MeleeCard, RangedCard, SiegeCard}
import card.weather.{Clear, Fog, Frost, Rain}
import munit.FunSuite

class WeatherActivateTests extends FunSuite {
  var board: Board = _
  var playerSection: BoardSection= _
  var opponentSection: BoardSection = _

  var melee: MeleeCard = _
  var melee1: MeleeCard = _
  var ranged: RangedCard = _
  var ranged1: RangedCard = _
  var siege: SiegeCard = _
  var siege1: SiegeCard = _

  val meleeBaseStr = 5
  val rangedBaseStr = 3
  val siegeBaseStr = 7

  override def beforeEach(context: BeforeEach): Unit = {
    playerSection = BoardSection()
    opponentSection = BoardSection()
    board = Board(playerSection, opponentSection)

    melee = MeleeCard(meleeBaseStr)
    ranged = RangedCard(rangedBaseStr)
    siege = SiegeCard(siegeBaseStr)
    melee1 = MeleeCard(meleeBaseStr)
    ranged1 = RangedCard(rangedBaseStr)
    siege1 = SiegeCard(siegeBaseStr)

    playerSection.placeMeleeCard(melee)
    playerSection.placeRangedCard(ranged)
    playerSection.placeSiegeCard(siege)

    opponentSection.placeMeleeCard(melee1)
    opponentSection.placeRangedCard(ranged1)
    opponentSection.placeSiegeCard(siege1)
  }

  test("Frost sets strength of all Melee cards to 1"){
    val frost = Frost()
    playerSection.place(frost)
    assertEquals(melee.getStrength, 1)
    assertEquals(melee1.getStrength, 1)

    assertEquals(ranged.getStrength, rangedBaseStr)
    assertEquals(ranged1.getStrength, rangedBaseStr)
    assertEquals(siege.getStrength, siegeBaseStr)
    assertEquals(siege1.getStrength, siegeBaseStr)
  }

  test("Fog sets strength of all ranged cards to 1"){
    val fog = Fog()
    playerSection.place(fog)
    assertEquals(ranged.getStrength, 1)
    assertEquals(ranged1.getStrength, 1)

    assertEquals(melee.getStrength, meleeBaseStr)
    assertEquals(melee1.getStrength, meleeBaseStr)
    assertEquals(siege.getStrength, siegeBaseStr)
    assertEquals(siege1.getStrength, siegeBaseStr)
  }

  test("Rain sets strength of all siege cards to 1"){
    val rain = Rain()
    playerSection.place(rain)
    assertEquals(siege.getStrength, 1)
    assertEquals(siege1.getStrength, 1)

    assertEquals(ranged.getStrength, rangedBaseStr)
    assertEquals(ranged1.getStrength, rangedBaseStr)
    assertEquals(melee.getStrength, meleeBaseStr)
    assertEquals(melee1.getStrength, meleeBaseStr)
  }

  test("CLear restores the base strenght of all affected cards"){
    playerSection.place(Frost())
    playerSection.place(Fog())
    playerSection.place(Rain())

    val clear = Clear()
    playerSection.place(clear)

    assertEquals(melee.getStrength, meleeBaseStr)
    assertEquals(melee1.getStrength, meleeBaseStr)
    assertEquals(ranged.getStrength, rangedBaseStr)
    assertEquals(ranged1.getStrength, rangedBaseStr)
    assertEquals(siege.getStrength, siegeBaseStr)
    assertEquals(siege.getStrength, siegeBaseStr)
  }

}




