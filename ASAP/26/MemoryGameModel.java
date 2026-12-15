import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MemoryGameModel {
    private static final int PAIRS_COUNT = 8;
    private final List<Card> cards = new ArrayList<>();
    private int firstIndex = -1;
    private int secondIndex = -1;
    private int moves = 0;
    private int matchedPairs = 0;

    public MemoryGameModel() {
        reset();
    }

    public void reset() {
        cards.clear();
        for (int i = 1; i <= PAIRS_COUNT; i++) {
            String path = "images/card" + i + ".png";
            cards.add(new Card(i, path));
            cards.add(new Card(i, path));
        }
        Collections.shuffle(cards);
        firstIndex = -1;
        secondIndex = -1;
        moves = 0;
        matchedPairs = 0;
    }

    // Возвращает: 0 — игнор, 1 — открыта 1-я карта, 2 — пара совпала, 3 — не совпала (нужна пауза)
    public int selectCard(int index) {
        if (index < 0 || index >= cards.size()) return 0;
        if (secondIndex != -1) return 0;
        Card card = cards.get(index);
        if (card.isRevealed() || card.isMatched()) return 0;

        card.setRevealed(true);
        if (firstIndex == -1) {
            firstIndex = index;
            return 1;
        }
        secondIndex = index;
        moves++;
        Card first = cards.get(firstIndex);
        if (first.getPairId() == card.getPairId()) {
            first.setMatched(true);
            card.setMatched(true);
            matchedPairs++;
            firstIndex = -1;
            secondIndex = -1;
            return 2;
        }
        return 3;
    }

    public void hideMismatch() {
        if (firstIndex != -1) cards.get(firstIndex).setRevealed(false);
        if (secondIndex != -1) cards.get(secondIndex).setRevealed(false);
        firstIndex = -1;
        secondIndex = -1;
    }

    public Card getCard(int index) { return cards.get(index); }
    public int getSize() { return cards.size(); }
    public int getMoves() { return moves; }
    public int getMatchedPairs() { return matchedPairs; }
    public int getTotalPairs() { return PAIRS_COUNT; }
    public boolean isWon() { return matchedPairs == PAIRS_COUNT; }
}
