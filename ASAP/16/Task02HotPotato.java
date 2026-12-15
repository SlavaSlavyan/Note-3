import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Task02HotPotato {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите количество игроков N: ");
        int n = sc.nextInt();
        System.out.print("Введите счёт K: ");
        int k = sc.nextInt();

        Queue<String> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            q.offer(String.valueOf((char) ('A' + i)));
        }

        while (q.size() > 1) {
            for (int i = 0; i < k - 1; i++) {
                q.offer(q.poll());
            }
            String out = q.poll();
            System.out.println("Выбывает: " + out + " | Осталось: " + q);
        }
        System.out.println("Победитель: " + q.peek());
    }
}
