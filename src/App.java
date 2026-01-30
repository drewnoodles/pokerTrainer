import card.*;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        
        

        Deck deck = new Deck();
        System.out.println("Deck size: " + deck.size());
        deck.shuffle();

        for (int i = 0; i < 5; i++) {
            System.out.println("Drew card: " + deck.draw());
        }

        System.out.println("Deck size after drawing 5 cards: " + deck.size());


    }
}
