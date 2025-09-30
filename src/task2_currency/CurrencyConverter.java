package task2_currency;

import java.util.*;

public class CurrencyConverter {
    private static final Map<String, Double> RATES = new HashMap<>();
    static {
        RATES.put("USD", 1.0);
        RATES.put("EUR", 0.95);
        RATES.put("GBP", 0.82);
        RATES.put("JPY", 144.5);
        RATES.put("CNY", 7.1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите сумму в USD: ");
        double amount = scanner.nextDouble();

        System.out.println("Конвертация:");
        for (Map.Entry<String, Double> entry : RATES.entrySet()) {
            double converted = amount * entry.getValue();
            System.out.println(entry.getKey() + ": " + converted);
        }
    }
}
