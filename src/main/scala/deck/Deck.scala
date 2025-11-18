package deck
import card.unit.{MeleeCard, RangedCard, SiegeCard}
import card.weather.{Clear, Fog, Frost, Rain}
import card.ACardArray

/**
 * Represents a player's deck of cards
 * @param nMelee amount of Melee cards in the deck
 * @param nRanged amount of Ranged cards in the deck
 * @param nSiege amount of Siege cards in the deck
 * @param nWeather amount of Weather cards in the deck
 */
class Deck(nMelee: Int = 9, nRanged: Int = 8, nSiege: Int = 5, nWeather: Int = 1) extends ACardArray {

  /**
   * Checks for equality with another object, they have to have the same cards, and be a Deck
   * @param o the other object to compare with
   * @return 'true' if equal, 'false' otherwise
   */
  override def equals(o: Any): Boolean = o match
    case o: Deck => this.cards == o.cards
    case _ => false
  
  // Here we call fillDeck according to the amounts of cards given in the constructor
  fillDeck(nMelee, nRanged, nSiege, nWeather)
  shuffle()

  /**
   * Fills the deck creating cards, the amounts correspond to the values sent in the constructor
   * @param iM amount of melee cards
   * @param iR amount of ranged cards
   * @param iS amount of siege cards
   * @param iW amount of weather cards
   */
  private def fillDeck(iM: Int, iR: Int, iS: Int, iW: Int): Unit = {
    for (_ <- 1 to math.max(0, iM)) {
      place(MeleeCard())
    }
    for (_ <- 1 to math.max(0, iR)) {
      place(RangedCard())
    }
    for (_ <- 1 to math.max(0, iS)) {
      place(SiegeCard())
    }
    for (_ <- 1 to math.max(0, iW)) {
      place(Frost())
      place(Fog())
      place(Rain())
      place(Clear())
    }
  }
}

