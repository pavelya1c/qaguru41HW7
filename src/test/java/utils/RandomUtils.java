package utils;

import com.github.javafaker.Faker;

import java.util.concurrent.ThreadLocalRandom;

public class RandomUtils {

    static Faker faker = new Faker();


    public static String getRandomCity(String value) {
        return switch (value) {
            case "Россия" -> faker.options().option("Казань", "Калининград", "Санкт-Петербург", "Южно-Сахалинск");
            case "Египет" -> faker.options().option("Хургада", "Шарм-эль-Шейх");
            default -> null;
        };
    }

    public static int getRandomInt(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }


    public static String getRandomDayFromCalendar() {
        return faker.number().numberBetween(1, 28) + "";
    }


}
