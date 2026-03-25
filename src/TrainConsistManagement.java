import java.util.ArrayList;
import java.util.List;
public class TrainConsistManagement {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        List<String> passengerBogies = new ArrayList<>();
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");
        System.out.println("\nPassenger Bogies after addition:");
        System.out.println(passengerBogies);
        passengerBogies.remove("AC Chair");
        System.out.println("\nPassenger Bogies after removal of AC Chair:");
        System.out.println(passengerBogies);
        if (passengerBogies.contains("Sleeper")) {
            System.out.println("\nSleeper bogie exists in the train consist.");
        } else {
            System.out.println("\nSleeper bogie does not exist in the train consist.");
        }
        System.out.println("\nFinal Train Consist:");
        System.out.println(passengerBogies);
        System.out.println("\nProgram continues...");
    }
}