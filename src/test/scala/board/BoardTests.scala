package board
import munit.FunSuite

class BoardTests extends FunSuite {
  var board: Board = _
  var playerSection: BoardSection = _
  var opponentSection: BoardSection = _
  
  override def beforeEach(context: BeforeEach): Unit ={
    playerSection = BoardSection()
    opponentSection = BoardSection()
    board = Board(playerSection, opponentSection)
  }
  
  test("Board assigns player and opponent sections correctly"){
    assertEquals(board.getPlayerSection, playerSection)
    assertEquals(board.getOpponentSection, opponentSection)
    assertNotEquals(playerSection, opponentSection)
  }
  
  test("Board is assigned correctly to each BoardSection"){
    val boardWeatherZone = board.getWeatherZone
    assertEquals(playerSection.getWeatherZone, boardWeatherZone)
    assertEquals(opponentSection.getWeatherZone, boardWeatherZone)
  }
  
  test("Weather zone is a shared instance"){
    val w1 = board.getPlayerSection.getWeatherZone
    val w2 = board.getOpponentSection.getWeatherZone
    val w3 = board.getWeatherZone
    
    assertEquals(w1, w2)
    assertEquals(w2, w3)
  }

}
