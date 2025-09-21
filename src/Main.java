import java.util.Scanner;

public class Main {
    static Warrior w1 = new Warrior("Alice", 100, 10);
    static Warrior w2 = new Warrior("Bob", 80, 15);

    public static void main(String[] args) {
        uiLoop();
    }

    public static void uiLoop() {
        Scanner scanner = new Scanner(System.in);

        while (w1.isAlive() && w2.isAlive()) {
            int action1 = inputStepForW(scanner , w1);
            if (action1 == 1) {
                w1.train();
            } else {
                w2.damage(w1.getPower());
            }

            if (!w2.isAlive()) {
                break;
            }

            int action2 = inputStepForW(scanner , w2);
            if (action2 == 1) {
                w2.train();
            } else {
                w1.damage(w2.getPower());
            }
        }

        printWinner();
    }

    public static int inputStepForW(Scanner scanner, Warrior w) {
        System.out.println(w1.getInfo());
        System.out.println(w2.getInfo());
        System.out.printf("Введите действие для игрока %s%n", w.getName());
        System.out.println("1 - тренироваться; 2 - атаковать");
        return scanner.nextInt();
    }

    public static void printWinner() {
        String winner;
        if (!w1.isAlive()) {
            winner = w2.getName();
        } else {
            winner = w1.getName();
        }
        System.out.printf("Победил %s%n", winner);
    }

}