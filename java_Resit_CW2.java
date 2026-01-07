package javaResit;

import java.util.Scanner;
import java.util.Random;

public class java_Resit_CW2 {
    
    public static void main(String[] args) { 
        int totalScore = 0;
        int totalScore1 = 0;
        int playerCount = 1;
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        
        
        int suit = 1;
        int suit1 = 2;
        int suit2 = 3;
        int suit3 = 4;
        int suit4 = 5;
        int suit5 = 6;
        int suit6 = 7;
        int suit7 = 8;
        int suit8 = 9;
        int suit9 = 10;
        int suit10 = 11;
        int suit11 = 12;
        int suit12 = 13;
        
        String cardName = "";
        
        
        System.out.println("----------------------------------------------------");
        System.out.println("|                    FACE VALUES                   |");
        System.out.println("----------------------------------------------------");
        card_Class suitChoice1 = new card_Class(suit, cardName, suit_Enum.SPADES);

        System.out.print(suit_Enum.SPADES);
        System.out.println(", Card: " + suitChoice1.suit + " gives " + suit);
        
        card_Class suitChoice2 = new card_Class(suit, cardName, suit_Enum.HEARTS);

        System.out.print(suit_Enum.HEARTS);
        System.out.println(", Card: " + suitChoice2.suit + " gives " + suit1);
        
        
        card_Class suitChoice3 = new card_Class(suit, cardName, suit_Enum.CLUBS);

        System.out.print(suit_Enum.CLUBS);
        System.out.println(", Card: " + suitChoice3.suit + " gives " + suit2);
        
        card_Class suitChoice4 = new card_Class(suit, cardName, suit_Enum.DIAMONDS);

        System.out.print(suit_Enum.DIAMONDS);
        System.out.println(", Card: " + suitChoice4.suit + " gives " + suit3);
        System.out.println("----------------------------------------------------");   
        
        System.out.println("----------------------------------------------------");
        System.out.println("|                    SUIT VALUES                   |");
        System.out.println("----------------------------------------------------");        
        
        card_Class rankChoice1 = new card_Class(suit, cardName, rank_Enum.ACE);

        System.out.print(rank_Enum.ACE);
        System.out.println(", Card: " + rankChoice1.rank + " gives " + suit);
        
        card_Class rankChoice2 = new card_Class(suit, cardName, rank_Enum.TWO);
 
        System.out.print(rank_Enum.TWO);
        System.out.println(", Card: " + rankChoice2.rank + " gives " + suit1);
        
        card_Class rankChoice3 = new card_Class(suit, cardName, rank_Enum.THREE);

        System.out.print(rank_Enum.THREE);
        System.out.println(", Card: " + rankChoice3.rank + " gives " + suit2);
        
        card_Class rankChoice4 = new card_Class(suit, cardName, rank_Enum.FOUR);

        System.out.print(rank_Enum.FOUR);
        System.out.println(", Card: " + rankChoice4.rank + " gives " + suit3);

        card_Class rankChoice5 = new card_Class(suit, cardName, rank_Enum.FIVE);

        System.out.print(rank_Enum.FIVE);
        System.out.println(", Card: " + rankChoice5.rank + " gives " + suit4);

        card_Class rankChoice6 = new card_Class(suit, cardName, rank_Enum.SIX);

        System.out.print(rank_Enum.SIX);
        System.out.println(", Card: " + rankChoice6.rank + " gives " + suit5);
        
        card_Class rankChoice7 = new card_Class(suit, cardName, rank_Enum.SEVEN);

        System.out.print(rank_Enum.SEVEN);
        System.out.println(", Card: " + rankChoice7.rank + " gives " + suit6);

        card_Class rankChoice8 = new card_Class(suit, cardName, rank_Enum.EIGHT);

        System.out.print(rank_Enum.EIGHT);
        System.out.println(", Card: " + rankChoice8.rank + " gives " + suit7); 
        
        card_Class rankChoice9 = new card_Class(suit, cardName, rank_Enum.NINE);

        System.out.print(rank_Enum.NINE);
        System.out.println(", Card: " + rankChoice9.rank + " gives " + suit8);
        
        card_Class rankChoice10 = new card_Class(suit, cardName, rank_Enum.TEN);

        System.out.print(rank_Enum.TEN);
        System.out.println(", Card: " + rankChoice10.rank + " gives " + suit9);
        
        card_Class rankChoice11 = new card_Class(suit, cardName, rank_Enum.JACK);

        System.out.print(rank_Enum.JACK);
        System.out.println(", Card: " + rankChoice11.rank + " gives " + suit10);
        
        card_Class rankChoice12 = new card_Class(suit, cardName, rank_Enum.QUEEN);

        System.out.print(rank_Enum.QUEEN);
        System.out.println(", Card: " + rankChoice12.rank + " gives " + suit11);
        
        card_Class rankChoice13 = new card_Class(suit, cardName, rank_Enum.KING);

        System.out.print(rank_Enum.KING);
        System.out.println(", Card: " + rankChoice13.rank + " gives " + suit12);  
        System.out.println("----------------------------------------------------");        
        

            String playAgain;
            
            

            System.out.println("----------------------------------------------------");        
            do{
                System.out.println("----------------------------------------------------"); 
                System.out.println("Round " + playerCount);
                System.out.println("----------------------------------------------------");  
               
                int c =1;
                do {
                suit_Enum randomSuit1 = suit_Enum.values()[random.nextInt(suit_Enum.values().length)];
                rank_Enum randomRank1 = rank_Enum.values()[random.nextInt(rank_Enum.values().length)];
            
                card_Class randomCard1 = new card_Class(randomRank1.ordinal() + 1, randomRank1.toString(), randomSuit1);
            
                int cardValue = (randomSuit1.ordinal() + 1) * (randomRank1.ordinal() + 1);
                totalScore += cardValue;
                
                System.out.println("Card " + c + ":" + randomSuit1 + " " + randomRank1); 
                System.out.println("Player gets " +((randomSuit1.ordinal() + 1) * (randomRank1.ordinal() + 1))); 
                
                c++;
                 
               }
               while(c <= 7);
                  System.out.println("----------------------------------------------------"); 
                  int count2 = (int)((Math.random()*1)+ 1);
                  System.out.println("Player " + count2 + " turn");
                  System.out.println("----------------------------------------------------"); 
                  System.out.println("Enter player card:");
                  int g = scanner.nextInt();
                  System.out.println("Player " + count2 + " picks " + g);
                  
                  int count = (int)((Math.random()*1)+ 1);
                  
                  int count1 = (count == 1) ? 2 : 1;
                  
                  
              
                  System.out.println("----------------------------------------------------"); 
                  System.out.println("Player " + count1+ " turn");
                  System.out.println("----------------------------------------------------"); 
                int c1 =1;
                do {
                suit_Enum randomSuit1 = suit_Enum.values()[random.nextInt(suit_Enum.values().length)];
                rank_Enum randomRank1 = rank_Enum.values()[random.nextInt(rank_Enum.values().length)];
            
                card_Class randomCard1 = new card_Class(randomRank1.ordinal() + 1, randomRank1.toString(), randomSuit1);
            
                int cardValue1 = (randomSuit1.ordinal() + 1) * (randomRank1.ordinal() + 1);
                totalScore1 += cardValue1;
                
                System.out.println("Card " + c1 + ":" + randomSuit1 + " " + randomRank1); 
                System.out.println("Player gets " + ((randomSuit1.ordinal() + 1) * (randomRank1.ordinal() + 1)));
                
                c1++;
                }
                
                while(c1 <= 7);
                System.out.println("----------------------------------------------------"); 
                
                System.out.println("Enter player card:");  
                
                  int k = scanner.nextInt();
                  System.out.println("Player " + count1 + " picks " + k); 
                  System.out.println("----------------------------------------------------"); 

  
                System.out.println("Player 1 currently has a total value of " + totalScore);
           
                if(totalScore == 100){
                    System.out.println("Player has scored exactly 100 which gives you " + playerCount +"points"); 
                }
                else if (totalScore > 100 && totalScore % 10 == 0){ 
                    System.out.println("Player has a multiple of 10 as it's above 100. This gives " + (((totalScore/ 10) - playerCount))+ " points");
                }   
                else {
                    System.out.println("Player doesn't score any points. Please continue and play another round.");
                }
                
                
                System.out.println("Player 2 currently has a total value of " + totalScore1);
              
                if(totalScore1 == 100){
                    System.out.println("Player has scored exactly 100 which gives you " + playerCount + " points");
                }
                else if (totalScore1 > 100 && totalScore1 % 10 == 0){ 
                    System.out.println("Player has a multiple of 10 as it's above 100. This gives " + (((totalScore1/ 10) - playerCount))+ " points");
                    
                }

                else {
                    System.out.println("Player doesn't score any points. Please continue and play another round.");
                }                
                
                
                System.out.println("Would you like to play another round?");
                System.out.println("Enter yes or no");
                scanner.nextLine();
                playAgain = scanner.nextLine();
                playerCount++;
      
                

        }
            
        
        
        while (playAgain.equalsIgnoreCase("yes"));
            
        System.out.println("Thanks for playing!");
        
        scanner.close();
        
        while(playerCount <= 14);
    }
           
     
}
