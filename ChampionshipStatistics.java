import java.util.*;

public class ChampionshipStatistics {

    // Private constructor to prevent instantiation (Utility Class)
    private ChampionshipStatistics() {}

    public static double calculateAveragePoints() {
        int totalDrivers = ChampionshipManager.getTotalDrivers();
        if (totalDrivers == 0) return 0.0;
        
        // Using (double) for type casting as we discussed!
        return (double) ChampionshipManager.calculateTotalChampionshipPoints() / totalDrivers; 
    }

    public static String findMostSuccessfulCountry() {
        ArrayList<Driver> drivers = ChampionshipManager.getInstance().getDrivers();
        if (drivers.isEmpty()) return "N/A";

        Map<String, Integer> countryPoints = new HashMap<>();
        for (Driver d : drivers) {
            countryPoints.put(d.getCountry(), 
                countryPoints.getOrDefault(d.getCountry(), 0) + d.getPoints());
        }

        return Collections.max(countryPoints.entrySet(), Map.Entry.comparingByValue()).getKey(); 
    }

    public static int countTotalRaces() {
        return ChampionshipManager.getTotalRaces();
    }
}