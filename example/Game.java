package org.example;
    import java.util.Random;
import java.util.Scanner;

    public class Game {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        public void startGame() {
            System.out.println("Добро пожаловать в игру 'Угадай число'!");

            while (true) {
                int maxNumber = chooseDifficulty();
                playRound(maxNumber);

                System.out.print("Хотите сыграть ещё раз? (y/n): ");
                String answer = scanner.next().toLowerCase();

                if (!answer.equals("y")) {
                    System.out.println("Спасибо за игру!");
                    break;
                }
            }
        }

        public int chooseDifficulty() {
            System.out.println("\nВыберите уровень сложности:");
            System.out.println("1 — Лёгкий (1–50)");
            System.out.println("2 — Средний (1–100)");
            System.out.println("3 — Сложный (1–500)");

            int choice = readIntInRange(1, 3);

            // заменено на if–else
            if (choice == 1) {
                return 50;
            } else if (choice == 2) {
                return 100;
            } else {
                return 500;
            }
        }

        public void playRound(int maxNumber) {
            int secret = random.nextInt(maxNumber) + 1;
            int attempts = 0;

            System.out.println("\nКомпьютер загадал число от 1 до " + maxNumber);
            System.out.println("Попробуй угадать!");

            while (true) {
                System.out.print("Введите число: ");
                int guess = readInt();
                attempts++;

                if (guess > secret) {
                    System.out.println("Слишком большое!");
                } else if (guess < secret) {
                    System.out.println("Слишком маленькое!");
                } else {
                    System.out.println(" Вы угадали число " + secret + " за " + attempts + " попыток!");
                    break;
                }
            }
        }

        public int readInt() {
            while (!scanner.hasNextInt()) {
                System.out.print("Ошибка! Введите число: ");
                scanner.next();
            }
            return scanner.nextInt();
        }

        public int readIntInRange(int min, int max) {
            int num = readInt();
            while (num < min || num > max) {
                System.out.print("Введите число от " + min + " до " + max + ": ");
                num = readInt();
            }
            return num;
        }
    }

