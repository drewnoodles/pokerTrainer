package card;

public enum Suit {
        HEARTS(" H"),
        DIAMONDS(" D"),
        CLUBS(" C"),
        SPADES(" S");
    

    private final String symbol;

    Suit(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return this.symbol;
    }

    @Override
    public String toString() {
        return this.symbol;
    }
}

    

