public class Main {
    public static void main(String[] args) {
        // 1. Get the ChampionshipManager singleton instance 
        ChampionshipManager manager = ChampionshipManager.getInstance();

        // 2. Create and configure cars (Demonstrating OCP and LSP) 
        RallyCar asphaltCar = new AsphaltCar("Toyota", "Yaris WRC", 380);
        RallyCar gravelCar = new GravelCar("Hyundai", "i20 N Rally1", 380);

        // 3. Create and register drivers (Dependency Injection of cars) 
        Driver driver1 = new Driver("Sébastien Ogier", "France", asphaltCar);
        Driver driver2 = new Driver("Kalle Rovanperä", "Finland", gravelCar);
        Driver driver3 = new Driver("Ott Tänak", "Estonia", gravelCar);
        Driver driver4 = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.registerDriver(driver1);
        manager.registerDriver(driver2);
        manager.registerDriver(driver3);
        manager.registerDriver(driver4);

        System.out.println("\n--- SIMULATING RACE 1: Rally Finland (Gravel) ---");
        // 4. Simulate Race 1 (Gravel surface) 
        simulateRace("Rally Finland (Jyväskylä)", new String[]{"Sébastien Ogier", "Ott Tänak", "Kalle Rovanperä", "Thierry Neuville"}, new int[]{25, 18, 15, 12});

        // 5. Demonstrate car switching before the next race 
        System.out.println("\n--- Switching Sébastien Ogier to a Gravel Car for specialized performance ---");
        driver1.setCar(new GravelCar("Toyota", "Yaris WRC Custom", 400));

        System.out.println("\n--- SIMULATING RACE 2: Monte Carlo Rally (Asphalt) ---");
        // 6. Simulate Race 2 (Asphalt surface) 
        simulateRace("Monte Carlo Rally (Monaco)", new String[]{"Kalle Rovanperä", "Thierry Neuville", "Sébastien Ogier", "Ott Tänak"}, new int[]{25, 18, 15, 12});

        // 7. Display Results, Standings, and Statistics 
        System.out.println("\n--- FINAL CHAMPIONSHIP RESULTS ---");
        ChampionshipManager.displayStandings();

        Driver leader = ChampionshipManager.getLeadingDriver();
        if (leader != null) {
            System.out.println("\n===== CHAMPIONSHIP LEADER =====");
            System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
        }

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipStatistics.countTotalRaces());
        System.out.println("Average Points Per Driver: " + String.format("%.2f", ChampionshipStatistics.calculateAveragePoints()));
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry());
        System.out.println("Total Championship Points: " + ChampionshipManager.calculateTotalChampionshipPoints());

        // 8. Demonstrate Car Performance Ratings [cite: 54, 64]
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance (on Gravel): " + gravelCar.calculatePerformance("gravel"));
        System.out.println("Asphalt Car Performance (on Asphalt): " + asphaltCar.calculatePerformance("asphalt"));
    }

    /**
     * Helper method to simulate a race and record results.
     */
    private static void simulateRace(String raceName, String[] names, int[] points) {
        System.out.println("Race: " + raceName);
        ChampionshipManager manager = ChampionshipManager.getInstance();
        
        for (int i = 0; i < names.length; i++) {
            // Find driver and add points
            for (Driver d : manager.getDrivers()) {
                if (d.getName().equals(names[i])) {
                    d.addPoints(points[i]);
                    
                    // Create and record race result 
                    RallyRaceResult result = new RallyRaceResult();
                    result.recordResult(names[i], i + 1, points[i]);
                    manager.addRaceResult(result);
                    System.out.println(result.getResultDetails());
                }
            }
        }
    }
}