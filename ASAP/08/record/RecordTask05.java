import java.util.ArrayList;
import java.util.List;

public class RecordTask05 {
    record Card(String suit, String rank) {}

    public static void main(String[] args) {
        String[] suits = {"Черви", "Бубны", "Трефы", "Пики"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Валет", "Дама", "Король", "Туз"};

        List<Card> deck = new ArrayList<>();
        for (String suit : suits) {
            for (String rank : ranks) {
                deck.add(new Card(suit, rank));
            }
        }

        for (String suit : suits) {
            System.out.print(suit + ": ");
            List<String> list = new ArrayList<>();
            for (Card c : deck) {
                if (c.suit().equals(suit)) list.add(c.rank());
            }
            System.out.println(String.join(", ", list));
        }
        System.out.println("Всего карт в колоде: " + deck.size());
    }
}
