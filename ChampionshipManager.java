
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ChampionshipManager {

    private static ChampionshipManager instance;

    private ArrayList<Driver> drivers;

    private ArrayList<RaceResult> races;

    private static int totalDrivers = 0;

    private static int totalRaces = 0;


    private ChampionshipManager() {
        this.drivers = new ArrayList<>();
        this.races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }

        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers ++;
        System.out.println("Driver registered:" + driver.getName());
    }

    public void addRaceResult(RaceResult result) {
        races.add(result) ;
        totalRaces ++;
    }


public ArrayList<Driver> getDrivers() {
    return drivers;
}

public ArrayList<RaceResult> getRaces() {
    return races;
}

// Requirements also mention static methods for these:
public static int getTotalDrivers() {
    return totalDrivers;
}

public static int getTotalRaces() {
    return totalRaces;
}

public static int calculateTotalChampionshipPoints() {
    int sum = 0;
    // We access the drivers via the singleton instance
    for (Driver driver : getInstance().getDrivers()) {
        sum += driver.getTotalPoints();
    }
    return sum;
}

public static void displayStandings() {
    System.out.println("===== CHAMPIONSHIP STANDINGS =====");
    ArrayList<Driver> sorted = new ArrayList<>(getInstance().getDrivers());
    sorted.sort((d1, d2) -> Integer.compare(d2.getTotalPoints(), d1.getTotalPoints()));
    for (int i = 0; i < sorted.size(); i++) {
        Driver d = sorted.get(i);
        System.out.println((i + 1) + ". " + d.getName() + " (" + d.getCountry() + "): " + d.getTotalPoints() + " points");
    }
}

public static Driver getLeadingDriver() {
    ArrayList<Driver> drivers = getInstance().getDrivers();
    if (drivers.isEmpty()) return null;
    return Collections.max(drivers, Comparator.comparingInt(Driver::getTotalPoints));
}







}
