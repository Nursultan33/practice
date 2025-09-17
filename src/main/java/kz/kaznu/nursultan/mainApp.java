package kz.kaznu.nursultan;

import java.util.Scanner;

public class mainApp {
    public static void main(String[] args) {
        int b = 10;
        short a =(short) b;
        System.out.println(a);
    }

    public static void intervalInput() {
        int min = 1;
        int max = 10;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число от " + min + "-" + max);
        int n;
        do {
            n = scanner.nextInt();
        } while (n < min || n > max);
        System.out.println("Вы ввели число: " + n);
    }

    public static void guessNumber() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Выберите сложность: 1-3");
        int difficulty = scanner.nextInt();
        int max;
        int tries;
        if (difficulty == 1) {
            max = 9;
            tries = 5;
        } else if (difficulty == 2) {
            max = 19;
            tries = 4;
        } else if (difficulty == 3) {
            max = 29;
            tries = 3;
        } else {
            System.out.println("Я не буду с вами играть. Вы читер!");
            return;
        }
        int aiNumber = (int) (Math.random() * (max + 1));
        System.out.println("Попробуйте угадать чисо от 0 до " + max + " с " + tries + " попыток");
        while (true) {
            int answer = scanner.nextInt();
            if (answer == aiNumber) {
                System.out.println("Вы победили");
                break;
            } else if (answer > aiNumber) {
                System.out.println("Вы не угадали. Загаданное число меньше");
            } else {
                System.out.println("Вы не угадали. Загаданное число больше");
            }
            tries--;
            if (tries == 0) {
                System.out.println("Вы проиграли");
                break;
            }
            System.out.println("У вас осталось попыток: " + tries);
        }
    }

    public static void calculator() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите 1 число");
        int a = scanner.nextInt();
        System.out.println("Введите операцию: + - * /");
        char operation = scanner.next().charAt(0);
        System.out.println("Введите 2 число");
        int b = scanner.nextInt();
        int result;
        if (operation == '+') {
            System.out.println(a + " + " + b + " = " + (a + b));
        } else if (operation == '-') {
            System.out.println(a + " - " + b + " = " + (a - b));
        } else if (operation == '*') {
            System.out.println(a + " * " + b + " = " + (a * b));
        } else if (operation == '/') {
            if (b == 0) {
                System.out.println("Делить на 0 нельзя!");
                return;
            }
            System.out.println(a + " / " + b + " = " + (a / b));
        } else {
            System.out.println("Введена неизвестная операция");
        }
    }
}
