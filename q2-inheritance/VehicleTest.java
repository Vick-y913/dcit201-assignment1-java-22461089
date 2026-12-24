// Name: Adzinyo Victoria
// Student ID: 22461089
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1000-24", 5, 5.00),
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GT-2222-23", 10.00, true),
            new Taxi("GW-3333-22", 10.00, false),
            new IntercityBus("AS-4444-24", 45, 20.00, "STC"),
            new VipBus("GE-5555-25", 35, 20.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName() + ": " + v.getDetails());
            System.out.println("  Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}
