package card
import board.zone.MeleeZone
import card.unit.{MeleeCard, MoralBoost, TightBond}
import munit.FunSuite

class AbilityTests extends FunSuite {

  var meleeZone: MeleeZone = _
  var card1: MeleeCard = _
  var card2: MeleeCard = _

  override def beforeEach(context: BeforeEach): Unit = {
    meleeZone = MeleeZone()
    card1 = MeleeCard("Pachirisu", 4, None)
    card2 = MeleeCard("Exeggcute", 3, None)
  }

  test("MoralBoost +1 strength to every other card in the zone"){
    meleeZone.place(card1)
    meleeZone.place(card2)
    val cardMoralBoost = MeleeCard("Sylveon", 3, Some(MoralBoost()))
    meleeZone.place(cardMoralBoost)
    assertEquals(card1.getStrength, 5)
    assertEquals(card2.getStrength, 4)
  }

  test("MoralBoost does not apply +1 strength to itself upon activation"){
    meleeZone.place(card1)
    val cardMoralBoost = MeleeCard("Espeon", 2, Some(MoralBoost()))
    meleeZone.place(cardMoralBoost)
    assertEquals(card1.getStrength, 5)
    assertEquals(cardMoralBoost.getStrength, 2)
  }

  test("MoralBoost does not do anything if there are no other cards"){
    val cardMoralBoost = MeleeCard("Jigglypuff", 2, Some(MoralBoost()))
    meleeZone.place(cardMoralBoost)
    assertEquals(cardMoralBoost.getStrength, 2)
    assertEquals(meleeZone.getCards.length, 1)
  }

  test("TightBond does not change it's own strength if not activated"){
    val cardTightBond = MeleeCard("Primarina", 5, Some(TightBond()))
    meleeZone.place(cardTightBond)
    assertEquals(cardTightBond.getStrength, 5)
  }

  test("if activated by another card, TightBond doubles that card and it's own's strength"){
    val cardTightBond = MeleeCard("Pachirisu", 2, Some(TightBond()))
    meleeZone.place(card1)
    meleeZone.place(cardTightBond)
    assertEquals(card1.getStrength, 8)
    assertEquals(cardTightBond.getStrength, 4)
  }

  test("TightBond doubles every matching card's strength"){
    val card3 = MeleeCard("Latios")
    val card4 = MeleeCard("Latios")
    meleeZone.place(card3)
    meleeZone.place(card4)
    val cardTightBond = MeleeCard("Latios", 7, Some(TightBond()))
    meleeZone.place(cardTightBond)
    assertEquals(card3.getStrength, 10)
    assertEquals(card4.getStrength, 10)
    assertEquals(cardTightBond.getStrength, 14)
  }

  test("TightBond does not activate if a matching name card is placed after"){
    val cardTightBond = MeleeCard("Exeggcute", 5, Some(TightBond()))
    meleeZone.place(cardTightBond)
    meleeZone.place(card2)
    assertEquals(cardTightBond.getStrength, 5)
    assertEquals(card2.getStrength, 3)
  }

  test("TightBond does not modify cards with different name upon activation"){
    val cardTightBond = MeleeCard("Pachirisu", 2, Some(TightBond()))
    meleeZone.place(card1)
    meleeZone.place(card2)
    meleeZone.place(cardTightBond)
    assertEquals(card1.getStrength, 8)
    assertEquals(cardTightBond.getStrength, 4)
    assertEquals(card2.getStrength, 3)
  }

}
