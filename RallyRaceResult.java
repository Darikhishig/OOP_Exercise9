public class RallyRaceResult implements RaceResult {
    private String driverName;
    private int position;
    private int points;
    

    @Override
    public void recordResult(String driverName, int position, int points) {
        this.driverName = driverName;
        this.position = position;
        this.points = points; 
    }

    @Override
    public String getResultDetails() {
        return "Position " + position + ": " + driverName + " - " + points + " points";
    }

}
