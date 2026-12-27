// Name: Essar Jehu | ID: 22479983 | Q2: Inheritance
public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);          // capacity is always 4
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20;           // add 20%
        }
        return fare;
    }

    @Override
    public String getDetails() {
        String ac = airConditioned ? "A/C: Yes" : "A/C: No";
        return super.getDetails() + " | " + ac;
    }
}