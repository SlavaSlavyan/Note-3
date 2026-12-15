import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Task01ShopQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите время обслуживания X (мин): ");
        int x = sc.nextInt();
        System.out.print("Введите длительность симуляции N (мин): ");
        int n = sc.nextInt();

        Queue<String> queue = new ArrayDeque<>();
        int busyUntil = 0;
        int served = 0;

        for (int min = 1; min <= n; min++) {
            String customer = "П" + min;
            queue.offer(customer);
            System.out.println("Минута " + min + ": пришёл " + customer);

            if (min >= busyUntil && !queue.isEmpty()) {
                String current = queue.poll();
                System.out.println("Минута " + min + ": обслуживается " + current);
                busyUntil = min + x;
                served++;
            }
        }

        System.out.println("Обслужено: " + served);
        System.out.println("Осталось в очереди: " + queue.size());
    }
}
