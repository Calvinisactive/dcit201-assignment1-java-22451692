public class TroTro extends Vehicle {
private String route;

public TroTro(String registrationNumber, int capacity,
              double baseFare, String route) {
    super(registrationNumber, capacity, baseFare);
    this.route = route;
}
}