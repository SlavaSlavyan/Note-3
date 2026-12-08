import java.util.Random;

/** Ход в игре: камень, ножницы или бумага. */
public enum Move {
    ROCK("камень"),
    SCISSORS("ножницы"),
    PAPER("бумага");

    private static final Random RANDOM = new Random();

    private final String title;

    Move(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    /** Возвращает true, если этот ход побеждает другой. */
    public boolean beats(Move other) {
        return (this == ROCK && other == SCISSORS)
                || (this == SCISSORS && other == PAPER)
                || (this == PAPER && other == ROCK);
    }

    public static Move random() {
        Move[] all = values();
        return all[RANDOM.nextInt(all.length)];
    }

    /** Разбирает ввод игрока. Возвращает null, если ввод не распознан. */
    public static Move parse(String input) {
        if (input == null) {
            return null;
        }
        String s = input.trim().toLowerCase().replace('ё', 'е');
        switch (s) {
            case "1": case "к": case "камень":
                return ROCK;
            case "2": case "н": case "ножницы":
                return SCISSORS;
            case "3": case "б": case "бумага":
                return PAPER;
            default:
                return null;
        }
    }
}
