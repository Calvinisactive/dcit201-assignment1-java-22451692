public class MomoWallet {

public static final double DAILY_LIMIT = 5000.0;

private String phoneNumber;
private String pin;
private double balance;
private double withdrawnToday;
private int transactionCount;
private String ownerName;

public MomoWallet(String ownerName, String phoneNumber, String pin) {

    if (ownerName == null || ownerName.trim().isEmpty()) {
        throw new IllegalArgumentException("Owner name cannot be empty");
    }

    if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
        throw new IllegalArgumentException("Phone number must contain 10 digits");
    }

    if (pin == null || !pin.matches("\\d{4}")) {
        throw new IllegalArgumentException("PIN must contain exactly 4 digits");
    }

    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;
    this.balance = 0.0;    this.withdrawnToday = 0.0;    this.transactionCount = 0;}



}