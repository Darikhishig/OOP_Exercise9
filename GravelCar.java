public class GravelCar extends RallyCar {

    public GravelCar(String make, String model, int horsePower) {
        super(make, model, horsePower);
        //TODO Auto-generated constructor stub
    }
    @Override
    public double calculatePerformance(String terrain) {
        if (terrain.equalsIgnoreCase("gravel")) {
            return this.getHorsePower() * 1.4;
        } else {
            return getHorsePower() * 0.8;
        }

        }

    }



