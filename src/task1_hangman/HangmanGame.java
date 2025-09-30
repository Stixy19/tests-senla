package task1_hangman;

import java.util.*;

public class HangmanGame {
    private static final String[] WORDS = {
            "JAVA", "PROGRAM", "COMPUTER", "HANGMAN", "DEVELOPER"
    };
    private static final int MAX_ATTEMPTS = 6;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String word = WORDS[new Random().nextInt(WORDS.length)];
        Set<Character> guessed = new HashSet<>();
        int attemptsLeft = MAX_ATTEMPTS;

        System.out.println("Добро пожаловать в игру 'Виселица'!");
        while (attemptsLeft > 0) {
            printWord(word, guessed);
            if (isWordGuessed(word, guessed)) {
                System.out.println("Поздравляем! Вы угадали слово: " + word);
                return;
            }
            System.out.print("Введите букву: ");
            String input = scanner.nextLine().toUpperCase();
            if (input.isEmpty()) continue;
            char guess = input.charAt(0);

            if (word.indexOf(guess) >= 0) {
                guessed.add(guess);
                System.out.println("Верно!");
            } else {
                attemptsLeft--;
                System.out.println("Неверно. Осталось жизней: " + attemptsLeft);
            }
        }
        System.out.println("Вы проиграли. Загаданное слово: " + word);
    }

    private static void printWord(String word, Set<Character> guessed) {
        for (char c : word.toCharArray()) {
            if (guessed.contains(c)) {
                System.out.print(c + " ");
            } else {
                System.out.print("_ ");
            }
        }
        System.out.println();
    }

    private static boolean isWordGuessed(String word, Set<Character> guessed) {
        for (char c : word.toCharArray()) {
            if (!guessed.contains(c)) return false;
        }
        return true;
    }
}
