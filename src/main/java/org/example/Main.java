package org.example;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Консольный калькулятор кинетической энергии с сохранением данных в bodies.json.
 * Файл читается при запуске и перезаписывается после каждого добавления или удаления.
 */
public class Main {
    private static final Path DATA_FILE = Path.of("bodies.json");

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        BodyStorage storage = new BodyStorage(DATA_FILE);

        List<Body> bodies;
        try {
            bodies = storage.load();
        } catch (IOException e) {
            System.out.println("Не удалось прочитать " + DATA_FILE.toAbsolutePath() + ": " + e.getMessage());
            System.out.println("Исправьте или удалите файл, чтобы не потерять данные при перезаписи.");
            return;
        }
        System.out.println("Загружено тел из файла: " + bodies.size());

        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("\n1 - Показать список  2 - Добавить тело  3 - Добавить автомобиль");
            System.out.println("4 - Добавить шар     5 - Удалить по номеру  0 - Выход");
            System.out.print("> ");
            if (!in.hasNextLine()) break;
            String choice = in.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> printAll(bodies);
                    case "2" -> {
                        bodies.add(new Body(askText(in, "Название"), askNumber(in, "Масса, кг"),
                                askNumber(in, "Скорость, м/с")));
                        storage.save(bodies);
                    }
                    case "3" -> {
                        bodies.add(new Car(askText(in, "Название"), askNumber(in, "Масса, кг"),
                                askNumber(in, "Скорость, м/с"), (int) askNumber(in, "Число пассажиров"),
                                askNumber(in, "Масса пассажира, кг")));
                        storage.save(bodies);
                    }
                    case "4" -> {
                        bodies.add(new RollingBall(askText(in, "Название"), askNumber(in, "Масса, кг"),
                                askNumber(in, "Скорость, м/с"), askNumber(in, "Радиус, м")));
                        storage.save(bodies);
                    }
                    case "5" -> {
                        int n = (int) askNumber(in, "Номер для удаления");
                        if (n < 1 || n > bodies.size()) {
                            System.out.println("Нет тела с таким номером");
                        } else {
                            bodies.remove(n - 1);
                            storage.save(bodies);
                        }
                    }
                    case "0" -> {
                        System.out.println("Данные сохранены в " + DATA_FILE.toAbsolutePath());
                        return;
                    }
                    default -> System.out.println("Неизвестная команда");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Не удалось сохранить файл: " + e.getMessage());
            }
        }
    }

    private static void printAll(List<Body> bodies) {
        if (bodies.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }
        double total = 0;
        for (int i = 0; i < bodies.size(); i++) {
            Body b = bodies.get(i);
            double e = b.kineticEnergy();
            total += e;
            System.out.printf("%d. %s%n   Кинетическая энергия: %.2f Дж%n", i + 1, b, e);
        }
        System.out.printf("Суммарная энергия: %.2f Дж%n", total);
    }

    private static String askText(Scanner in, String prompt) {
        System.out.print(prompt + ": ");
        return in.nextLine().trim();
    }

    private static double askNumber(Scanner in, String prompt) {
        System.out.print(prompt + ": ");
        String s = in.nextLine().trim().replace(',', '.');
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Введите число");
        }
    }
}
