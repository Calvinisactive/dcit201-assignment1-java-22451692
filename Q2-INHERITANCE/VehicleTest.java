public class VehicleTest {

public static void main(String[] args) {

    Vehicle[] vehicles = {
        new TroTro("GR-1234-24", 15, 10.0, "Accra to Kasoa"),
        new Taxi("GR-5678-24", 4, 15.0, true),
        new IntercityBus("GR-9012-24", 45, 30.0, "STC"),
        new VipBus("GR-3456-24", 30, 50.0, "VIP Jeoun", true)
    };

    double distance = 20.0;

    for (Vehicle vehicle : vehicles) {
        System.out.println(vehicle.getDetails());
        System.out.printf("Fare for %.1f km: GHS %.2f%n",
                distance, vehicle.calculateFare(distance));
        System.out.println("--------------------------------");
    }
}
}