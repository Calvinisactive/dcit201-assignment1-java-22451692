public class VipBus extends IntercityBus {


private boolean hasWiFi;

public VipBus(String registrationNumber, int capacity,
              double baseFare, String company, boolean hasWiFi) {
    super(registrationNumber, capacity, baseFare, company);
    this.hasWiFi = hasWiFi;
}

@Override
public double calculateFare(double km) {
    return super.calculateFare(km) * 1.5;
}

@Override
public String getDetails() {
    return super.getDetails() + " | Wi-Fi: " + hasWiFi;
}
}