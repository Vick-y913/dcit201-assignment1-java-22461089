// Name: Adzinyo Victoria
// Student ID: 22461089
// Question 2

public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare); // a taxi always has 4 seats
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
