
package javaResit;

public class card_Class { 
    String name;
    int choice;

    suit_Enum suit;
    rank_Enum rank;
    
    card_Class(int choice, String name, suit_Enum suit){
        this.choice = choice;
        this.name = name;
        this.suit = suit;
    }
    
    card_Class(int choice, String name, rank_Enum rank){
        this.choice = choice;
        this.name = name;
        this.rank = rank;

    }

    }

