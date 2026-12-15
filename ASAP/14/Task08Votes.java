import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class Task08Votes {
    private static final String FILE = "votes.dat";
    private static final int REC_SIZE = 12; // int (4) + long (8)

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "rw")) {
            while (true) {
                System.out.println("\n1 — Добавить голос | 2 — Изменить голос | 3 — Результаты | 4 — Показать голос | 0 — Выход");
                System.out.print("Выбор: ");
                int choice = Integer.parseInt(sc.nextLine().trim());
                if (choice == 0) break;

                switch (choice) {
                    case 1 -> {
                        System.out.print("Кандидат (1-3): ");
                        int cand = Integer.parseInt(sc.nextLine().trim());
                        if (cand < 1 || cand > 3) { System.out.println("Неверный кандидат!"); break; }
                        raf.seek(raf.length());
                        raf.writeInt(cand);
                        raf.writeLong(System.currentTimeMillis());
                        System.out.println("Голос добавлен (запись " + (raf.length() / REC_SIZE) + ")");
                    }
                    case 2 -> {
                        long total = raf.length() / REC_SIZE;
                        System.out.print("Номер записи (1-" + total + "): ");
                        int num = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Новый кандидат (1-3): ");
                        int cand = Integer.parseInt(sc.nextLine().trim());
                        if (num < 1 || num > total || cand < 1 || cand > 3) {
                            System.out.println("Некорректные данные!");
                            break;
                        }
                        raf.seek((long) (num - 1) * REC_SIZE);
                        raf.writeInt(cand);
                        System.out.println("Запись " + num + " обновлена");
                    }
                    case 3 -> {
                        long total = raf.length() / REC_SIZE;
                        int[] counts = new int[4];
                        raf.seek(0);
                        for (long i = 0; i < total; i++) {
                            int c = raf.readInt();
                            raf.readLong();
                            if (c >= 1 && c <= 3) counts[c]++;
                        }
                        System.out.println("Всего голосов: " + total);
                        int winner = 1;
                        for (int c = 1; c <= 3; c++) {
                            System.out.println("Кандидат " + c + ": " + counts[c]);
                            if (counts[c] > counts[winner]) winner = c;
                        }
                        System.out.println("Победитель: кандидат " + winner);
                    }
                    case 4 -> {
                        long total = raf.length() / REC_SIZE;
                        System.out.print("Номер записи (1-" + total + "): ");
                        int num = Integer.parseInt(sc.nextLine().trim());
                        if (num < 1 || num > total) { System.out.println("Неверный номер!"); break; }
                        raf.seek((long) (num - 1) * REC_SIZE);
                        int c = raf.readInt();
                        long ts = raf.readLong();
                        System.out.println("Запись " + num + ": кандидат=" + c + ", timestamp=" + ts);
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
