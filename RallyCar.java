public abstract class RallyCar {

    private String make;
    private String model;
    private int horsePower;

    public RallyCar(String make, String model, int  horsePower) {
        this.make = make;
        this.model = model;
        this.horsePower = horsePower;
    }

    public abstract double calculatePerformance(String terrain);

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getHorsePower() {
        return horsePower;
    }

    }




