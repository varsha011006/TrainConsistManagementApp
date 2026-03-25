import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
class Bogie {
    private String name;
    private int capacity;
    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
    public String getName() {
        return name;
    }
    public int getCapacity() {
        return capacity;
    }
    public String toString() {
        return name + " (" + capacity + ")";
    }
}
public class TrainConsistManagement {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        List<Bogie> passengerBogies = new ArrayList<>();
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair", 56));
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("First Class", 40));
        passengerBogies.add(new Bogie("AC Chair", 56));
        System.out.println("\nOriginal Bogie List:");
        passengerBogies.forEach(System.out::println);
        Map<String, List<Bogie>> groupedBogies = passengerBogies.stream()
                .collect(Collectors.groupingBy(Bogie::getName));
        System.out.println("\nGrouped Bogies by Type:");
        groupedBogies.forEach((type, bogies) -> {
            System.out.println(type + " -> " + bogies);
        });
        System.out.println("\nOriginal List After Grouping (Unchanged):");
        passengerBogies.forEach(System.out::println);
        System.out.println("\nProgram continues...");
    }
}