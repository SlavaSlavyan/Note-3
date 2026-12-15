import java.util.*;

public class Task03RoundRobin {
    static class Task {
        String name;
        int remaining;
        Task(String name, int remaining) {
            this.name = name;
            this.remaining = remaining;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите количество задач N: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        Queue<Task> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Имя задачи " + (i + 1) + ": ");
            String name = sc.nextLine().trim();
            System.out.print("Количество тиков для " + name + ": ");
            int ticks = Integer.parseInt(sc.nextLine().trim());
            queue.offer(new Task(name, ticks));
        }

        Map<String, Integer> finishTime = new LinkedHashMap<>();
        int tick = 0;
        while (!queue.isEmpty()) {
            tick++;
            Task t = queue.poll();
            t.remaining--;
            if (t.remaining == 0) {
                System.out.println("Тик " + tick + ": " + t.name + " -> " + t.name + " завершена");
                finishTime.put(t.name, tick);
            } else {
                System.out.println("Тик " + tick + ": " + t.name);
                queue.offer(t);
            }
        }

        System.out.println("\nЗавершение:");
        finishTime.forEach((k, v) -> System.out.println(k + ": тик " + v));
    }
}
