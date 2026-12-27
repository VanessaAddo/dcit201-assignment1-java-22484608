// Addo Vanessa Naa Adoley 22484608 Q2 - Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GW-4717-24", 25, 8.0, "Madina - Adenta"),
                new Taxi("GT-6291-23", 5.0, true),
                new IntercityBus("GR-2178-22", 35, 50.0, "STC"),
                new VipBus("GE-9271-24", 60, 85.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", distanceKm, v.calculateFare(distanceKm));
        }
    }
}
