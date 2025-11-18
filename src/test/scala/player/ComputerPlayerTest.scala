package player

import board.{Board, BoardSection}
import card.Card
import card.unit.{MeleeCard, RangedCard}
import card.weather.Frost
import munit.FunSuite

class ComputerPlayerTest extends FunSuite{
  var board: Board = _
  var computerSection: BoardSection = _
  var opponentSection: BoardSection = _
  var computerPlayer: ComputerPlayer = _
  
  var card1: Card = _
  var card2: Card = _
  var weatherCard: Card = _

  override def beforeEach(context: BeforeEach): Unit = {
    computerSection = BoardSection()
    opponentSection = BoardSection()
    board = Board(computerSection, opponentSection)
    
    computerPlayer = ComputerPlayer("IA", computerSection)
    computerPlayer.getHand.getCards.clear()
    computerSection.getCards.clear()
    opponentSection.getCards.clear()
    
    card1 = MeleeCard("shinx", 5, None)
    card2 = RangedCard("swirlix", 10, None)
    weatherCard = Frost()
  }
  
  test("If computer's (cardsInBoard.str + hand.str) > opponent's (cardsInBoard.str), play a random card in hand"){
    computerPlayer.getHand.place(card2)
    opponentSection.placeMeleeCard(MeleeCard(5))
    
    val turn = computerPlayer.playTurn(opponentSection)
    
    assert(!turn, "Computer Player skipped it's turn")
    assertEquals(computerPlayer.getHand.getCards.length, 0)
    assertEquals(computerSection.getCards.length, 1)
    assertEquals(computerSection.getCards.head.getName, "swirlix")
  }

  test("Case 1: If computer's (cardsInBoard.str + hand.str) < opponent's (cardsInBoard.str), play a weather card if available"){
    computerPlayer.getHand.place(card1)
    computerPlayer.getHand.place(weatherCard)
    opponentSection.placeMeleeCard(MeleeCard(10))
    
    val turn = computerPlayer.playTurn(opponentSection)
    
    assert(!turn, "Computer Player skipped it's turn")
    assertEquals(computerPlayer.getHand.getCards.length, 1)
    assertEquals(computerPlayer.getHand.getCards.head.getName, "shinx")
    assertEquals(board.getWeatherZone.getCards.length, 1)
    assertEquals(board.getWeatherZone.getCards.head.getName, "Frost")
  }
  
  test("Case 2: ... if no weather card available, computer skips it's turn"){
    computerPlayer.getHand.place(card1)
    opponentSection.placeMeleeCard(MeleeCard(10))

    val turn = computerPlayer.playTurn(opponentSection)

    assert(turn, "Computer Player should have skipped it's turn")
    assertEquals(computerPlayer.getHand.getCards.length, 1)
    assertEquals(computerSection.getCards.length, 0)
  }
  
  test("if no cards, skip turn"){
    opponentSection.placeMeleeCard(MeleeCard(10))
    
    val turn = computerPlayer.playTurn(opponentSection)
    
    assert(turn, "Computer Player should have skipped it's turn")
    assertEquals(computerPlayer.getHand.getCards.length, 0)
    assertEquals(computerSection.getCards.length, 0)
  }
  
  test("if computer's (cardsInBoard.str + hand.str) == opponent's (cardsInBoard.str), same logic as <"){
    computerPlayer.getHand.place(card2)
    opponentSection.placeMeleeCard(MeleeCard(10))

    val turn = computerPlayer.playTurn(opponentSection)

    assert(turn, "Computer Player should have skipped it's turn")
    assertEquals(computerPlayer.getHand.getCards.length, 1)
    assertEquals(computerSection.getCards.length, 0)
  }
  
}
