public class Card {
    private final int pairId;
    private final String imagePath;
    private boolean revealed;
    private boolean matched;

    public Card(int pairId, String imagePath) {
        this.pairId = pairId;
        this.imagePath = imagePath;
        this.revealed = false;
        this.matched = false;
    }

    public int getPairId() { return pairId; }
    public String getImagePath() { return imagePath; }
    public boolean isRevealed() { return revealed; }
    public boolean isMatched() { return matched; }

    public void setRevealed(boolean revealed) { this.revealed = revealed; }
    public void setMatched(boolean matched) {
        this.matched = matched;
        if (matched) this.revealed = true;
    }
}
