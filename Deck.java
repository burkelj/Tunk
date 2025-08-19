import java.util.ArrayList;
import java.util.Random;
//import java.util.Scanner;
//import java.util.Map;
import java.util.Collections;
import java.util.List;
//import java.util.Scanner;
//import java.util.stream.Collectors;

//import Card.Suit;
//import java.util.Map;
//import java.util.HashMap;
public class Deck{
//public Card card;
public ArrayList<Card> deck = new ArrayList<Card>(52);
private List<Card> HumanPlayerHand;
private List<Card> ComputerPlayerHand;
private List<Card> DiscardPile;
private List<Card> StockPile;
private List<Card> RankList;
private List<Card> SequenceList;
public ArrayList<Integer> GetRanks = new ArrayList<Integer>();
public List<Integer> ChangeFaceCards = new ArrayList<Integer>();
public List<String> HumanStrings;
public List<Integer> ScoreCards = new ArrayList<Integer>(7);
public List<Integer> PlayerHand = new ArrayList<Integer>();
public List<Card.Suit> HumanSuits = new ArrayList<Card.Suit>();
public List<Card.Suit> StockSuits = new ArrayList<Card.Suit>();
public List<Card.Suit> DiscardSuits = new ArrayList<Card.Suit>();
public List<Card.Suit> ComputerSuits = new ArrayList<Card.Suit>();
private static Integer HumanTotalScore = 0;
private static Integer ComputerTotalScore = 0;
private static Integer LosingScore = 100;
public Deck(){
	for(int rank = 1; rank<=13; rank++) {
		for(Card.Suit suit:Card.Suit.values()) {
				deck.add(new Card(rank,suit));
			}
		}
	  Collections.shuffle(deck);
	  HumanPlayerHand = new ArrayList<>(deck.subList(0,7));
	  ComputerPlayerHand = new ArrayList<>(deck.subList(8,15));
	  DiscardPile = new ArrayList<>();
	  DiscardPile.add(deck.get(16));
	  StockPile = new ArrayList<>(deck.subList(17,52));
	  RankList = new ArrayList<>();
	  SequenceList = new ArrayList<>();
	  //StockPile.toString();
	  //System.out.println(deck);
	}
     public Integer getLosingScore() {
    	 return LosingScore;
     }
     public List<Card> getHumanHand(){
    	 return HumanPlayerHand;
     }
     public List<Card> getDiscardPile(){
    	 return DiscardPile;
     }
     public List<Card> getStockPile(){
    	 return StockPile;
     }
     
     public List<Card> getComputerHand(){
    	 return ComputerPlayerHand;
     }
     public List<Card> getRankList(){
    	 return RankList;
     }
     public List<Card> getSequenceList(){
    	 return SequenceList;
     }
     public String HumanHandTextString(int index) {
    	 String HumanText = HumanPlayerHand.get(index).toString();
    	 return HumanText;
     }
     public String DiscardTextString(int index) {
    	 String DiscardText = DiscardPile.get(index).toString();
    	 return DiscardText;
     }
     public String ComputerTextString(int index) {
    	 String ComputerText = ComputerPlayerHand.get(index).toString();
    	 return ComputerText;
     }
     
      public List<Card> RemoveStockpileToHuman() {
    		  
    	  Card HumanStockPileDraw = StockPile.remove(0);
    	  HumanPlayerHand.add(HumanStockPileDraw);
    	  System.out.println(HumanPlayerHand);
    	  System.out.println(StockPile);
    	  //return HumanPlayerHand;
    	 
    	  //else {
    		  //Collections.shuffle(deck);
    		  //HumanPlayerHand = new ArrayList<>(deck.subList(0,7));
    		  //ComputerPlayerHand = new ArrayList<>(deck.subList(8,15));
    		  //DiscardPile = new ArrayList<>();
    		  //DiscardPile.add(deck.get(16));
    		  //StockPile = new ArrayList<>(deck.subList(17,52));
    	  //}
    	  return HumanPlayerHand;
    	  //else {return null;}
      }
      public List<Card> RemoveStockPileToComputer(){
    	  Card ComputerStockPileDraw = StockPile.remove(0);
    	  ComputerPlayerHand.add(ComputerStockPileDraw);
    	  return ComputerPlayerHand;
    	  
      }
      public List<Card> DiscardFromComputerHand(){
    	  Random random = new Random();
    	  int RandomCardIndex = random.nextInt(ComputerPlayerHand.size());
    	  Card RandomCard = ComputerPlayerHand.get(RandomCardIndex);
    	  ComputerPlayerHand.remove(RandomCard);
    	  DiscardPile.add(RandomCard);
    	  return ComputerPlayerHand;
      }
      
      public void Reshuffle() {
    	  Collections.shuffle(deck);
		  HumanPlayerHand = new ArrayList<>(deck.subList(0,7));
		  ComputerPlayerHand = new ArrayList<>(deck.subList(8,15));
		  DiscardPile = new ArrayList<>();
		  DiscardPile.add(deck.get(16));
		  StockPile = new ArrayList<>(deck.subList(17,52));
    	  
      }
      
      public List<Card> MatchingRankCards(int index){
    	if(index >= 0 && index < HumanPlayerHand.size()) {
    		Card RemoveFromHand = HumanPlayerHand.remove(index);
    		RankList.add(RemoveFromHand);
    		System.out.println(HumanPlayerHand);
    		System.out.println(RankList);
    	}
    	return HumanPlayerHand;
      }
      
      public List<Card> MatchingSequenceCards(int index){
      	if(index >= 0 && index < HumanPlayerHand.size()) {
      		Card RemoveFromHand = HumanPlayerHand.remove(index);
      		SequenceList.add(RemoveFromHand);
      		System.out.println(HumanPlayerHand);
      	}
      	return HumanPlayerHand;
        }
      public List<Integer> ComputerHandSetRemoval(){
    	  List<Integer> ComputerRanksRemoved = ComputerCardRanks();
    	  System.out.println(ComputerSuits);
    	  System.out.println(ComputerRanksRemoved);
    	  RemoveMatchingRanks(ComputerRanksRemoved);
    	  List<Integer> FilteredComputerRanks = SuitRanks(ComputerRanksRemoved,ComputerSuits);
    	  //ComputerSuitsRemoved.clear();
    	  return FilteredComputerRanks;
      }
      public List<Integer> RemoveMatchingSetsAndScore(){
    	  List<Integer>  RanksAddedBack = HumanCardRanks();
    	  List<Integer>  MatchingRanksToBeRemoved = MatchingRankList();
    	  List<Integer>  SequenceRanksToBeRemoved = SequenceRankList();
    	  List<Card.Suit> SuitsInSequence = HumanCardSuits();
    	  if(RankList.size() >=3 || SequenceList.size() >=3 || RankList.size() >=3 && SequenceList.size()>=3) {
    		 RemoveMatchingRanks(MatchingRanksToBeRemoved);
    		 RanksAddedBack.addAll(MatchingRanksToBeRemoved);
    		 if(!MatchingRanksToBeRemoved.isEmpty()) {
    			 for(Card card:RankList) {
    				 if(MatchingRanksToBeRemoved.contains(card.getRank())) {
    					 HumanPlayerHand.add(card);
    				 }
    			 }
    		 }
    		 RankList.clear();
    		 List<Integer> RemovedSequences = SuitRanks(SequenceRanksToBeRemoved,SuitsInSequence);
    		//List<Integer> CardSequence = SuitRanks(RanksToBeRemoved,TunkSuits);
    		 RanksAddedBack.addAll(RemovedSequences);
    		 if(!RemovedSequences.isEmpty()) {
    			 for(Card card:SequenceList) {
    				 if(RemovedSequences.contains(card.getRank())) {
    					 HumanPlayerHand.add(card);
    				 }
    			 }
    		 }
    		 SequenceList.clear();
    		 SuitsInSequence.clear();
    		//TunkSuits.clear();
    		//System.out.println(TunkSuits);
    		//System.out.println(CardSequence);
    		//RemoveMatchingRanks(CardSequence);
    		//System.out.println(RanksAddedBack);
    		//RanksAddedBack.addAll(CardSequence);
    		//CardSequence.clear();
    		//RanksToBeRemoved.clear();
    		//System.out.println(CardSequence);
    	  }
    	  return RanksAddedBack;
	    }
          
      public Integer CalculateHumanScore() {
    	  List<Integer> ScoreHumanCards = RemoveMatchingSetsAndScore();
    	  FacesToTen(ScoreHumanCards);
    	  int HumanHandScore = ScoreHand(ScoreHumanCards);
    	  HumanTotalScore += HumanHandScore;
    	  return HumanTotalScore;
      }
      public Integer CalculateComputerScore() {
    	  List<Integer> ScoreComputerCards = ComputerCardRanks();
    	  FacesToTen(ScoreComputerCards);
    	  int ComputerHandScore = ScoreHand(ScoreComputerCards);
    	  ComputerTotalScore += ComputerHandScore;
    	  return ComputerTotalScore;
      }
      
      
      public List<Card> RemoveFromHand(int index){
      	if(index >= 0 && index < HumanPlayerHand.size()) {
      		Card RemoveFromHand = HumanPlayerHand.remove(index);
      		DiscardPile.add(RemoveFromHand);
      		System.out.println(HumanPlayerHand);
      	}
      	return DiscardPile;
        }
      
      
      public List<Card> RemoveDiscardPile(){
    	  Card RemoveFromDiscardPile = DiscardPile.removeLast();
    	  HumanPlayerHand.add(RemoveFromDiscardPile);
    	  return HumanPlayerHand;
      }
      
       

     //pre-conditions: Get the ranks from the HumanPlayerHand, which are of type int.
     //post-conditions: The ranks from the HumanPlayerHand have been obtained.
	private ArrayList<Integer> HumanCardRanks() {
		ArrayList<Integer> HumanRanks = new ArrayList<Integer>();
		for(Card card:HumanPlayerHand) {
			HumanRanks.add(card.getRank());
			//Collections.sort(HumanRanks);
		}
	    //System.out.println(HumanRanks);
		return HumanRanks;
	}
	public ArrayList<Integer> MatchingRankList(){
		ArrayList<Integer> MatchingRanks = new ArrayList<Integer>();
		for(Card card:RankList) {
			MatchingRanks.add(card.getRank());
		}
		System.out.println(MatchingRanks);
		return MatchingRanks;
	}
	
	public ArrayList<Integer> SequenceRankList(){
		ArrayList<Integer> RanksForSequences = new ArrayList<Integer>();
		for(Card card:SequenceList) {
			RanksForSequences.add(card.getRank());
		}
		System.out.println(RanksForSequences);
		return RanksForSequences;
	}
	public ArrayList<Card> UnmatchedCardsByRankList(){
		ArrayList<Card> UnmatchedCardsRanks = new ArrayList<Card>();
		ArrayList<Integer> RanksForCards = MatchingRankList();
		for(Card card:RankList) {
			if(RanksForCards.contains(card.getRank())) {
				UnmatchedCardsRanks.add(card);
			}
		}
		return UnmatchedCardsRanks;
	}
	
	//pre-conditions: Get the ranks from the ComputerPlayerHand, which are of type int.
    //post-conditions: The ranks from the ComputerPlayerHand have been obtained.
	public ArrayList<Integer> ComputerCardRanks() {
		ArrayList<Integer> ComputerRanks = new ArrayList<Integer>();
		for(Card card:ComputerPlayerHand) {
			ComputerRanks.add(card.getRank());
			//Collections.sort(HumanRanks);
		}
	    //System.out.println(GetRanks.subList(0, 7));
		return ComputerRanks;
	}
	//pre-conditions: Get the suits from the HumanPlayerHand.
    //post-conditions: The suits from the HumanPlayerHand have been obtained and put in a list.
	public List<Card.Suit> HumanCardSuits(){
		for(Card card:SequenceList) {
			HumanSuits.add(card.getSuit());
		}
		System.out.println(HumanSuits);
		return HumanSuits;
	}
	//pre-conditions: Get the suits from the ComputerPlayerHand.
    //post-conditions: The suits from the ComputerPlayerHand have been obtained.
	public List<Card.Suit> ComputerCardSuits(){
		for(Card card:ComputerPlayerHand) {
			ComputerSuits.add(card.getSuit());
		}
		//System.out.println(GetSuits);
		return ComputerSuits;
	}
	//pre-conditions: Put ranks into Lists based on what suit they belong to, remove sequences, and then add the lists of what remains.
	//post-conditions: Ranks are put into lists based on their suit, sequences are removed from those lists, the remaining numbers are added into a new list.
	public List<Integer>SuitRanks(List<Integer> ranks, List<Card.Suit> suits){
		List<Integer> DiamondRanks = new ArrayList<>();
		List<Integer> HeartRanks = new ArrayList<>();
		List<Integer> SpadeRanks = new ArrayList<>();
		List<Integer> ClubRanks = new ArrayList<>();
		for(int i = 0; i < suits.size();i++) {
			Integer rank = ranks.get(i);
			if(suits.get(i) == Card.Suit.DIAMONDS) {
				DiamondRanks.add(rank);
			}
			else if(suits.get(i) == Card.Suit.HEARTS) {
				HeartRanks.add(rank);
			}
			else if(suits.get(i) == Card.Suit.SPADES) {
				SpadeRanks.add(rank);
				
			}
			else if(suits.get(i) == Card.Suit.CLUBS) {
				ClubRanks.add(rank);
				
			}
			    
		}
		System.out.println(DiamondRanks);
		System.out.println(HeartRanks);
		System.out.println(SpadeRanks);
		System.out.println(ClubRanks);
		List<Integer> NewDiamonds = RemoveSequences(DiamondRanks);
		List<Integer> NewHearts = RemoveSequences(HeartRanks);
		List<Integer> NewSpades = RemoveSequences(SpadeRanks);
		List<Integer> NewClubs = RemoveSequences(ClubRanks);
		List<Integer> AddLists = new ArrayList<>();
		AddLists.addAll(NewDiamonds);
	    AddLists.addAll(NewHearts);
	    AddLists.addAll(NewSpades);
	    AddLists.addAll(NewClubs);
		return AddLists;
	}
	
	

	//pre-conditions: Remove sequence of 3 or 4 numbers from the given list.
	//post-conditions: Sequence of numbers has been removed.
	public List<Integer>RemoveSequences(List<Integer> SequenceOfRanks){
		List<Integer> RemoveRankSequence = new ArrayList<>();
		Collections.sort(SequenceOfRanks);
			for(int i = 0; i < SequenceOfRanks.size() - 2; i++) {
				if(SequenceOfRanks.get(i) + 1 == SequenceOfRanks.get(i+1) && SequenceOfRanks.get(i) + 2 == SequenceOfRanks.get(i+2) ) {
					RemoveRankSequence.add(SequenceOfRanks.get(i));
	                RemoveRankSequence.add(SequenceOfRanks.get(i + 1));
	                RemoveRankSequence.add(SequenceOfRanks.get(i + 2));
	                if(SequenceOfRanks.contains(2)) {
	                	RemoveRankSequence.add(2);
	                }
				
				if(i + 3 < SequenceOfRanks.size() && SequenceOfRanks.get(i) + 3 ==SequenceOfRanks.get(i + 3)) {
					RemoveRankSequence.add(SequenceOfRanks.get(i+3));
				}
				}
				
		          
			}
			 
		  SequenceOfRanks.removeAll(RemoveRankSequence);
		  
		return SequenceOfRanks;
		
	}
	//pre-conditions:Remove set of 3 or 4 cards of the same rank, or set of 3 cards in the same rank and 2.
	//post-conditions: Set of same ranks/set of same ranks with a 2 is removed from the list.
	public List<Integer> RemoveMatchingRanks(List<Integer> PlayerHand){
		//PlayerHand = RemoveSequences();
		List<Integer> RemoveRanks = new ArrayList<>();
		for(Integer rank:PlayerHand) {
			int RankInstances = Collections.frequency(PlayerHand, rank);
		    if(RankInstances >= 3 && !RemoveRanks.contains(rank)) {
				RemoveRanks.add(rank);
			}
		    System.out.println(RemoveRanks);
		}
		
		//if(PlayerHand.contains(2)) {
			//RemoveRanks.add(2);
		//}
		for (Integer rank:RemoveRanks) {
			PlayerHand.removeIf( n -> n.equals(rank));
			if(PlayerHand.contains(2)) {
				PlayerHand.remove(Integer.valueOf(2));
			}

		}//System.out.println(RemoveRanks);
		return PlayerHand;
	}

	//pre-conditions: Change Face cards (Jacks, Queens, Kings) from 11,12,13 to 10.
	//post-conditions: Face cards are now equal to 10.
    public List<Integer> FacesToTen(List<Integer>ChangeFaceCards){
    	//Collections.sort(ChangeFaceCards);
    	//System.out.println(ChangeFaceCards);
    	for(int FaceIndex = 0; FaceIndex<ChangeFaceCards.size(); FaceIndex++) {
    	if(ChangeFaceCards.get(FaceIndex) ==11||ChangeFaceCards.get(FaceIndex) == 12||ChangeFaceCards.get(FaceIndex) ==13) { 
    		ChangeFaceCards.set(FaceIndex, 10);
    	}	
    	}
    	System.out.println(ChangeFaceCards);
    	
    	return ChangeFaceCards;
    
	
}
    //public void HumanHandToTen(){
    	//ArrayList<Integer> ConvertHandToTen = HumanCardRanks();
    	//FacesToTen(ConvertHandToTen);
    //}
    //pre-conditions: Score the cards in a player's hand.
    //post-conditions: Cards have been scored.
    public int ScoreHand(List<Integer> ScoreCards) {
    	int HandScore = 0;
    	for(Integer rank:ScoreCards) {
    		HandScore += rank;
    	}
        //System.out.println("Your hand score is:" + HandScore);
    	//System.out.println("Your current score is:" + TotalScore);
    	System.out.println(HandScore);
    	return HandScore;
    }
    
    //public int GetTotalScore(List<Integer>Total) {
    	//int CurrentScore = ScoreHand();
        //TotalScore += CurrentScore;
    	//System.out.println("Your current score is:" + TotalScore);
    	//if(TotalScore >=100) {
    		//System.out.println("You have lost the game. Final score is:" + TotalScore);
    		//System.exit(0);
    	
        //}
    	//return TotalScore;
    //}


    
}