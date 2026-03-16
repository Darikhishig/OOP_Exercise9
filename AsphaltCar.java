public class AsphaltCar extends RallyCar {
    public AsphaltCar (String make, String model, int horsePower) {
        super(make, model, horsePower);
}

    @Override
    public double calculatePerformance(String terrain) {
        // TODO Auto-generated method stub
        if (terrain.equalsIgnoreCase("asphalt")) {
            return this.getHorsePower() * 1.6;
        } else {
            return getHorsePower() * 0.9;
        }

    }
}