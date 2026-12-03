import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

/**
 * Задача 2. Симуляция лифта (очередь).
 *
 * Каждую минуту приходит один человек и встаёт в очередь.
 * Если лифт на этаже и в очереди набралось K человек — он уезжает с первыми K.
 * Поездка занимает N минут, лифт возвращается пустым на минуте (отъезд + N).
 * Пока лифт в пути, люди продолжают приходить и ждать в очереди.
 */
public class Main {
    static final int TOTAL_MINUTES = 20;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите K (вместимость лифта): ");
        int k = in.nextInt();
        System.out.print("Введите N (минут на поездку): ");
        int n = in.nextInt();

        if (k <= 0 || n < 0) {
            System.out.println("K должно быть > 0, N должно быть >= 0");
            return;
        }

        Queue<String> queue = new ArrayDeque<>();
        int liftReturnsAt = 0;   // минута, с которой лифт снова доступен
        int personCounter = 0;

        for (int minute = 1; minute <= TOTAL_MINUTES; minute++) {
            if (minute == liftReturnsAt && liftReturnsAt > 1) {
                // информативная строка о возвращении лифта
                System.out.println("Минута " + minute + ": лифт вернулся пустым");
            }

            personCounter++;
            String person = "П" + personCounter;
            queue.add(person);

            boolean liftAtFloor = minute >= liftReturnsAt;

            if (liftAtFloor && queue.size() >= k) {
                List<String> passengers = new ArrayList<>();
                for (int i = 0; i < k; i++) {
                    passengers.add(queue.poll());
                }
                liftReturnsAt = minute + n;
                System.out.println("Минута " + minute + ": пришёл " + person
                        + " → лифт уехал с " + passengers
                        + ", в очереди " + queue.size());
            } else {
                System.out.println("Минута " + minute + ": пришёл " + person
                        + ", в очереди " + queue.size());
            }
        }

        System.out.println();
        System.out.println("Итого в очереди в конце: " + queue.size());
    }
}
