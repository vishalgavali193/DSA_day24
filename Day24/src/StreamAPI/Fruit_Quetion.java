package StreamAPI;

import java.util.*;
import java.util.stream.*;

class Fruit {
    private String name;
    private String color;
    private int calories;
    private int price;

    public Fruit(String name, String color, int calories, int price) {
        this.name = name;
        this.color = color;
        this.calories = calories;
        this.price = price;
    }

    public String getName() { return name; }
    public String getColor() { return color; }
    public int getCalories() { return calories; }
    public int getPrice() { return price; }

    @Override
    public String toString() {
        return name + " | " + color + " | " + calories + " | " + price;
    }
}

public class Fruit_Quetion {
    public static void main(String[] args) {

        List<Fruit> fruits = Arrays.asList(
                new Fruit("Apple", "Red", 95, 120),
                new Fruit("Banana", "Yellow", 110, 40),
                new Fruit("Orange", "Orange", 80, 60),
                new Fruit("Strawberry", "Red", 50, 200),
                new Fruit("Kiwi", "Green", 70, 150)
        );

        // 1. Low calorie fruits (<100) sorted descending by calories
        System.out.println("1. Low calorie fruits sorted (desc):");
        fruits.stream()
                .filter(f -> f.getCalories() < 100)
                .sorted(Comparator.comparing(Fruit::getCalories).reversed())
                .map(Fruit::getName)
                .forEach(System.out::println);

        // 2. Color wise list of fruit names
        System.out.println("\n2. Color wise fruit list:");
        Map<String, List<String>> colorMap =
                fruits.stream()
                        .collect(Collectors.groupingBy(
                                Fruit::getColor,
                                Collectors.mapping(Fruit::getName, Collectors.toList())
                        ));

        colorMap.forEach((color, names) ->
                System.out.println(color + " -> " + names)
        );

        // 3. Only RED fruits sorted by price ascending
        System.out.println("\n3. RED fruits sorted by price:");
        fruits.stream()
                .filter(f -> f.getColor().equalsIgnoreCase("Red"))
                .sorted(Comparator.comparing(Fruit::getPrice))
                .forEach(System.out::println);
    }
}

