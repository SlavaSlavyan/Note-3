public abstract class Player {
    protected final String name;
    protected final Symbol symbol;

    public Player(String name, Symbol symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() { return name; }
    public Symbol getSymbol() { return symbol; }

    public abstract Move chooseMove(Board board);
}