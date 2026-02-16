package StreamAPI;
import java.util.*;
import java.util.stream.*;

class Traderr {
    private String name;
    private String city;

    public Traderr(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() { return name; }
    public String getCity() { return city; }

    @Override
    public String toString() {
        return name + " - " + city;
    }
}

public class cityTrading {
    public static void main(String[] args) {

        List<Traderr> traders = Arrays.asList(
                new Traderr("Aman", "Pune"),
                new Traderr("Riya", "Mumbai"),
                new Traderr("Karan", "Pune"),
                new Traderr("Neha", "Delhi"),
                new Traderr("Vikas", "Indore")
        );

        // 1. Unique cities where traders work
        System.out.println("1. Unique cities:");
        traders.stream()
                .map(Traderr::getCity)
                .distinct()
                .forEach(System.out::println);

        // 2. Traders from Pune sorted by name
        System.out.println("\n2. Traders from Pune sorted by name:");
        traders.stream()
                .filter(t -> t.getCity().equalsIgnoreCase("Pune"))
                .sorted(Comparator.comparing(Traderr::getName))
                .forEach(System.out::println);

        // 3. String of all traders names sorted alphabetically
        String names =
                traders.stream()
                        .map(Traderr::getName)
                        .sorted()
                        .collect(Collectors.joining(", "));

        System.out.println("\n3. All trader names sorted:");
        System.out.println(names);

        // 4. Are any traders based in Indore?
        boolean anyIndore =
                traders.stream()
                        .anyMatch(t -> t.getCity().equalsIgnoreCase("Indore"));

        System.out.println("\n4. Any trader from Indore? " + anyIndore);
    }
}
