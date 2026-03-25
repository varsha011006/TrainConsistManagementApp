import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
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
        return "Bogie: " + name + " | Capacity: " + capacity;
    }
}
public class TrainConsistManagement {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        List<Bogie> passengerBogies = new ArrayList<>();
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair", 56));
        passengerBogies.add(new Bogie("First Class", 40));
        System.out.println("\nBefore Sorting:");
        for (Bogie bogie : passengerBogies) {
            System.out.println(bogie);
        }
        passengerBogies.sort(Comparator.comparingInt(Bogie::getCapacity));
        System.out.println("\nAfter Sorting by Capacity (Ascending):");
        for (Bogie bogie : passengerBogies) {
            System.out.println(bogie);
        }
        System.out.println("\nProgram continues...");
    }
}