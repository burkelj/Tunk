import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.HashMap;
import java.util.Collections;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.List;
import java.util.Scanner;
public class DisplayCards extends JPanel  {
	public Deck deck;
	private boolean isTunkPressed = false;
	public List<String> Stockpile;
	public List<String> HumanPlayer;
	public List<String> ComputerPlayer;
	public List<String> Discardpile;
	public String StockCard = null;
	public String PlayAgain = null;
	public String HumanGameOver = null;
	public String ComputerGameOver = null;
	public String Exceed100 = null;
	public boolean StockCardDrawn = false;
	public boolean AllowDiscard = false;
	private boolean PickFromDiscard = true;
	public boolean Ranks = false;
	public boolean ReshuffleDeck = false;
	public boolean Sequences = false;
	int CardWidth = 110;
	int CardHeight = 120;
	//private ArrayList<Integer> HumanRanks;
	public ArrayList<Integer> StockpileRanks;
	public ArrayList<Integer> DiscardpileRanks;
	public String HumanPlayerScore = null;
	public String FinalScore = null;
	public String ComputerPlayerScore = null;
	public List<Card.Suit> HumanSuits;
	public List<Card.Suit> StockPileSuits;
	public List<Card.Suit> DiscardPileSuits;
	private ArrayList<Integer> ComputerRanks;
	private List<Card.Suit> ComputerHandSuits;
	 //public static Integer HumanTotalScore = 0;
	 //public static Integer ComputerTotalScore = 0;
	public DisplayCards(Deck deck) {
		this.deck = deck;
		//this.HumanRanks = deck.HumanCardRanks();
		this.HumanSuits = deck.HumanCardSuits();
		this.ComputerRanks = deck.ComputerCardRanks();
		//this.ComputerHandSuits = deck.ComputerCardSuits();
		//Collections.sort(HumanPlayer);
		this.setLayout(null);
		JButton StockPileButton = new JButton("StockPile");
		JButton TunkButton = new JButton("Call Tunk");
		JButton MatchingRanks = new JButton("Matching Ranks");
		JButton MatchingSequences = new JButton("Sequences");
		//JButton ExitButton = new JButton("Exit");
		JButton NewHand = new JButton("New Hand");
		JButton Score = new JButton("Score");
		PlayAgain = "Play Another hand?";
		NewHand.setBounds(275,300,130,100);
		NewHand.setEnabled(false);
		TunkButton.setBounds(705, 450, 100, 70);
		TunkButton.setEnabled(false);
		StockPileButton.setBounds(600,300, 110,120);
		Score.setBounds(1000, 325, 100, 70);
		Score.setEnabled(false);
		MatchingRanks.setBounds(1200,325,125,40);
		MatchingRanks.setEnabled(false);
		MatchingSequences.setBounds(1200,400,125,40);
		MatchingSequences.setEnabled(false);
        this.add(StockPileButton);
        this.add(TunkButton);
        this.add(Score);
        this.add(NewHand);
        this.add(MatchingRanks);
        this.add(MatchingSequences);
        //pre-conditions: Remove a card from the Stockpile and put it in the human player's hand.
        //post-conditons: Card from Stockpile has been removed and put in the human player's hand.
        //Test Case:[9 of DIAMONDS, 10 of DIAMONDS, 5 of DIAMONDS, 6 of DIAMONDS, 10 of HEARTS, Queen of HEARTS, 4 of HEARTS]
        //[9, 10, 5, 6, 10, 12, 4]
        		//[DIAMONDS, DIAMONDS, DIAMONDS, DIAMONDS, HEARTS, HEARTS, HEARTS]
        //[9 of DIAMONDS, 10 of DIAMONDS, 5 of DIAMONDS, 6 of DIAMONDS, 10 of HEARTS, Queen of HEARTS, 4 of HEARTS, 6 of CLUBS]
        //[9, 10, 5, 6, 10, 12, 4, 6]
        //[DIAMONDS, DIAMONDS, DIAMONDS, DIAMONDS, HEARTS, HEARTS, HEARTS, CLUBS]
        
        StockPileButton.addActionListener(new ActionListener() {
			@SuppressWarnings("unused")
			public void actionPerformed(ActionEvent e) {
				if(!deck.getStockPile().isEmpty()) {
				deck.RemoveStockpileToHuman();
				repaint();
				StockPileButton.setEnabled(false);
				TunkButton.setEnabled(true);
				AllowDiscard = true;
				}
				else {
				  NewHand.setEnabled(true);
				  StockPileButton.setEnabled(false);
			      ReshuffleDeck = true;
			      AllowDiscard = false;
			      
				}
				//CallTunk = true;
				}
        });
        //pre-conditions: Allow a player to call Tunk, remove matching sets from the player hands, and score.
        //post-conditions: Matching sets have been removed and player hands have been scored.
        //Test Case:
          TunkButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				AllowDiscard = false;
				PickFromDiscard = false;
				TunkButton.setEnabled(false);
				MatchingRanks.setEnabled(true);
				MatchingSequences.setEnabled(true);
				//Score.setEnabled(true);
				isTunkPressed = true;
			    repaint();
				
				
			}
        	  
          });
          
          MatchingRanks.addActionListener(new ActionListener() {
        	  public void actionPerformed(ActionEvent e) {
        		  MatchingRanks.setEnabled(false);
        		  Ranks = true;
        		  Sequences = false;
     
        	  }
          });
          
          MatchingSequences.addActionListener(new ActionListener() {
        	  public void actionPerformed(ActionEvent e) {
        		  MatchingSequences.setEnabled(false);
        		  Sequences = true;
        		  Ranks = false;
     
        	  }
          });
          
          
          //pre-conditions: Allow player to exit the game.
          //post-conditions: Player has exited the game.
          Score.addActionListener(new ActionListener() {

  			@Override
  			public void actionPerformed(ActionEvent e) {
  				Integer HumanScoreTotal = deck.CalculateHumanScore();
  				Integer ComputerScoreTotal = deck.CalculateComputerScore();
  				MatchingRanks.setEnabled(false);
			    MatchingSequences.setEnabled(false);
  				Ranks = false;
  				//deck.CalculateScore();
  				NewHand.setEnabled(true);
  				ReshuffleDeck = true;
  				HumanPlayerScore = "Your Current Score is:" + HumanScoreTotal.toString();
  				ComputerPlayerScore = "Your Current Score is:" + ComputerScoreTotal.toString();
  				if(HumanScoreTotal >=deck.getLosingScore() && HumanScoreTotal > ComputerScoreTotal) {
  					HumanGameOver = "The Human Player has lost the Game";
  					AllowDiscard = false;
  				    NewHand.setEnabled(false);
  				    Score.setEnabled(false);
  				    repaint();
  				}
  				else if (ComputerScoreTotal >= deck.getLosingScore() && ComputerScoreTotal > HumanScoreTotal) {
  					ComputerGameOver = "The Computer Player has lost the Game";
  					AllowDiscard = false;
  				    NewHand.setEnabled(false);
  				    Score.setEnabled(false);
  				    repaint();
  				}
  			    else {
  				 NewHand.setEnabled(true);
  				 //ReshuffleDeck = true;
  				 Score.setEnabled(false);
  				 repaint();
  				
  				}
  			}
          	  
            });
         //pre-conditions: Allow the human player to deal a new hand if Stockpile runs out or the Tunk portion ends with no winner or loser.
         //post-conditions: These conditions above have been fulfilled.
         NewHand.addActionListener(new ActionListener() {
  			public void actionPerformed(ActionEvent e) {
  				    if(ReshuffleDeck) {
  				    	deck.Reshuffle();
  				    	StockPileButton.setEnabled(true);
  				    	MatchingSequences.setEnabled(false);
  				    	NewHand.setEnabled(false);
  				    	PickFromDiscard = true;
  				    	Sequences = false;
  				    	isTunkPressed = false;
  				    }
  				    
  					repaint();
  		    
  				
  			}
          });
         //pre-conditions: Allow the human player to discard, allows computer player to pick a card and discard, or allows human player to pick from the discard pile.
         //post-conditions: These requirements have been fulfilled.
         addMouseListener(new MouseAdapter() {
        	    public void mousePressed(MouseEvent e) {
        	        // Check for discarding when allowed
        	        if (AllowDiscard) {
        	            for (int i = 0; i < deck.getHumanHand().size(); i++) {
        	                int cardX = 300 + i * (CardWidth + 15);
        	                int cardY = 550;
        	                if (e.getX() >= cardX && e.getX() <= cardX + CardWidth &&
        	                    e.getY() >= cardY && e.getY() <= cardY + CardHeight) {
        	                	deck.RemoveFromHand(i);
        	                	if(!deck.getStockPile().isEmpty()) {
        	                	deck.RemoveStockPileToComputer();
        	                	deck.DiscardFromComputerHand();
        	                	}
        	                	else {
        	                		NewHand.setEnabled(true);
        	                		ReshuffleDeck = true;
        	                		StockPileButton.setEnabled(false);
        	                	}
        	                	repaint();
         	                	AllowDiscard = false;
        	                	TunkButton.setEnabled(false);
       	                	    StockPileButton.setEnabled(true);
      	            }
        	        }
       	        }
        	        else if (PickFromDiscard) {
        	            for (int i = 0; i < deck.getDiscardPile().size(); i++) {
        	                int cardX = 800;
        	                int cardY = 300;
        	                if (e.getX() >= cardX && e.getX() <= cardX + CardWidth &&
        	                    e.getY() >= cardY && e.getY() <= cardY + CardHeight) {
        	                	deck.RemoveDiscardPile();
        	                	StockPileButton.setEnabled(false);
        	                	//PickFromDiscard = false;
        	                	TunkButton.setEnabled(true);
        	                	AllowDiscard = true;
        	                    repaint();
        	                    break;
        	                }
        	            }
        	        }
        	        if (Ranks) {
        	            for (int i = 0; i < deck.getHumanHand().size(); i++) {
        	                int cardX = 300 + i * (CardWidth + 15);
        	                int cardY = 550;
        	                if (e.getX() >= cardX && e.getX() <= cardX + CardWidth &&
        	                    e.getY() >= cardY && e.getY() <= cardY + CardHeight) {
        	                	deck.MatchingRankCards(i);
        	                    deck.MatchingRankList();
        	                    if(deck.getRankList().size() >=3) {
        	                    	Score.setEnabled(true);
        	                    }
        	                	repaint();
         	                	AllowDiscard = false;
         	                    PickFromDiscard = false;
        	                	//TunkButton.setEnabled(false);
        	                	
       	                	    //StockPileButton.setEnabled(true);
      	            }
        	        }
       	        }
        	        if (Sequences) {
        	            for (int i = 0; i < deck.getHumanHand().size(); i++) {
        	                int cardX = 300 + i * (CardWidth + 15);
        	                int cardY = 550;
        	                if (e.getX() >= cardX && e.getX() <= cardX + CardWidth &&
        	                    e.getY() >= cardY && e.getY() <= cardY + CardHeight) {
        	                	deck.MatchingSequenceCards(i);
        	                    deck.MatchingRankList();
        	                	
        	                    if(deck.getSequenceList().size() >=3) {
        	                    	Score.setEnabled(true);
        	                    }
        	                    
        	                	repaint();
         	                	AllowDiscard = false;
         	                    PickFromDiscard = false;
        	                	//TunkButton.setEnabled(false);
        	                	
       	                	    //StockPileButton.setEnabled(true);
      	            }
        	        }
       	        }
        	    }
        	});

          
             
             
          
        
			//@Override
			/*public void mouseClicked(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}

			
          });*/
        
      
	}
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		if(HumanPlayerScore!= null) {
			g.setColor(Color.BLACK);
			//g.setFont(new Font("Arial", Font.BOLD, 16));
			g.drawString(HumanPlayerScore, 700,700);
		}
		if(HumanGameOver!= null) {
			g.setColor(Color.BLACK);
			//g.setFont(new Font("Arial", Font.BOLD, 16));
			g.drawString(HumanGameOver, 700,720);
		}
		
		if(ComputerPlayerScore!= null) {
			g.setColor(Color.BLACK);
			//g.setFont(new Font("Arial", Font.BOLD, 16));
			g.drawString(ComputerPlayerScore, 675,200);
		}
		if(ComputerGameOver!= null) {
			g.setColor(Color.BLACK);
			//g.setFont(new Font("Arial", Font.BOLD, 16));
			g.drawString(ComputerGameOver, 675,250);
		}
		if(Exceed100!= null) {
			g.setColor(Color.BLACK);
			//g.setFont(new Font("Arial", Font.BOLD, 16));
			g.drawString(Exceed100, 675,250);
		}
		
		if(PlayAgain!= null) {
			g.setColor(Color.BLACK);
			g.drawString(PlayAgain, 275, 250);
		}
		
		if(StockCard != null) {
			int x = 1180;
			int y = 550;
			g.setColor(Color.GRAY);
			g.fillRect(x, y, CardWidth, CardHeight);
			String StockText = StockCard;
		    FontMetrics metrics = g.getFontMetrics();
			int textWidth = metrics.stringWidth(StockText);
			int textHeight = metrics.getAscent();
			int textX = x + (CardWidth - textWidth) / 2;
			int textY = y + (CardHeight - textHeight) / 2;
			g.setColor(Color.BLACK);
			g.drawString(StockText, textX, textY);
					
		}
		
		int discardx = 800;
		int discardy = 300;
		for (int i = 0; i < deck.getDiscardPile().size(); i++) {
			g.setColor(Color.GRAY);
			g.fillRect(discardx, discardy, CardWidth, CardHeight);
			String DiscardPileText = deck.DiscardTextString(i);
			FontMetrics metrics = g.getFontMetrics();
			int textWidth = metrics.stringWidth(DiscardPileText);
			int textHeight = metrics.getAscent();
			int discardtextx = discardx + (CardWidth - textWidth) / 2;
			int discardtexty = discardy + (CardHeight - textHeight) / 2; 
		    g.setColor(Color.BLACK);
			g.drawString(DiscardPileText, discardtextx, discardtexty);
		}
		int HumanX = 300;
		int HumanY = 550;
		for(int i = 0; i < deck.getHumanHand().size(); i++) {
			g.setColor(Color.GRAY);
			g.fillRect(HumanX, HumanY, CardWidth, CardHeight);
			String HumanPlayerText = deck.HumanHandTextString(i);
			FontMetrics metrics = g.getFontMetrics();
			int textWidth = metrics.stringWidth(HumanPlayerText);
			int textHeight = metrics.getAscent();
			int Humantextx = HumanX + (CardWidth - textWidth) / 2;
			int Humantexty = HumanY + (CardHeight - textHeight) / 2; 
		    g.setColor(Color.BLACK);
			g.drawString(HumanPlayerText, Humantextx, Humantexty);
			HumanX += CardWidth + 15;
			
		}
		if(isTunkPressed) {
		int ComputerX = 300;
		int ComputerY = 20;
		for(int i = 0; i < deck.getComputerHand().size(); i++) {
			g.setColor(Color.GRAY);
			g.fillRect(ComputerX, ComputerY, CardWidth, CardHeight);
			String ComputerPlayerText = deck.ComputerTextString(i);
			FontMetrics metrics = g.getFontMetrics();
			int textWidth = metrics.stringWidth(ComputerPlayerText);
			int textHeight = metrics.getAscent();
			int Computertextx = ComputerX + (CardWidth - textWidth) / 2;
			int Computertexty = ComputerY + (CardHeight - textHeight) / 2; 
		    g.setColor(Color.BLACK);
			g.drawString(ComputerPlayerText, Computertextx, Computertexty);
			ComputerX += CardWidth + 15;
			
		}
		}
	}
	@SuppressWarnings("static-access")
	public static void main(String[]args) {
		Deck deck = new Deck();
		System.out.println(deck);
		//deck.RemoveFromStockPile();
		//deck.StockPileDraw();
		DisplayCards display = new DisplayCards(deck);
        //System.out.println
        //System.out.println(deck.StockStrings());
        //Collections.sort(HumanPlayer);
        //System.out.println(HumanPlayer);
		//deck.DeckToString();
		JFrame frame = new JFrame("Tunk");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(400,400);
		frame.add(display);
		frame.setVisible(true);
	    //ArrayList<String> ShowDeck = deck.DeckToString();
	    //System.out.println(ShowDeck);
	    //System.out.println(deck.CreateStockpile());
	    //JFrame frame = new JFrame("Tunk");
	    //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    //frame.setSize(800,800);
	    //frame.setVisible(true);
		
		
		
		
		
		//deck.RemoveSequences();
		//System.out.println(deck.Player1Hand());
		//deck.CreateDiscardPile();
	    //String PickCard = scan.nextLine();
	    //if(PickCard.equals("S")) {
	    	//deck.PickCardFromStockPile();
	    	//deck.ShowStockPileCardDiscarded();
	    //}
	    //else if(PickCard.equals("D")) {
	    	//deck.PickCardFromDiscardPile();
	    	//deck.ShowDiscardPileCardDiscarded();
	    //}
		//System.out.println("Player 1 calls Tunk:");
		//deck.GetTotalScore();
		
		//System.out.println("Play another hand Yes/No?");
		//String answer = scan.nextLine();
		//if(answer.equals("No")) {
			//PlayRound = false;
		//}
		
		}
		//System.out.println(deck.ScoreFaceCards());
		//System.out.println(deck.Player1Cards());

}
