
import java.util.*;
public class Card {
	public Deck deck;
   //pre-conditions: Put Suit values in the enum class.
	//post-conditions: Suit values are put in the enum class.
   public enum Suit{
	   HEARTS,DIAMONDS,CLUBS,SPADES
   }
   private int rank;
   private Suit suit;
    
//Pre-conditions: Construct the Card class
//Post-conditions: Card class has been constructed. 
public Card(int rank, Suit suit) {
	   this.rank = rank;
	   this.suit = suit;
   }

public int getRank() {
	return rank;
}
public Suit getSuit() {
	return suit;
}
public ArrayList<Integer> GetRanks(){
	ArrayList<Integer> CardRanks = deck.HumanCardRanks();
	return CardRanks;
	
}
//pre-conditions: Convert instances of int ranks to String instances, and then combine the string with the enum values.
//post-conditions: The ranks have been converted to Strings and put with enum values. 
public String toString() {
	String RankIntToString;
	RankIntToString = String.valueOf(rank);
	if(rank == 1) {
		RankIntToString = "Ace";
		
	}
	else if(rank== 11) {
		RankIntToString = "Jack";
	}
	else if(rank == 12) {
		RankIntToString = "Queen";
	}
	else if(rank ==13) {
		RankIntToString = "King";
	}
	return RankIntToString + " of " + suit;
}
   
}

