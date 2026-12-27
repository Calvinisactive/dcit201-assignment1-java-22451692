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


public boolean deposit(double amount) {

    if (amount <= 0) {
        return false;
    }

    balance += amount;
    transactionCount++;

    return true;
}


public boolean withdraw(double amount, String enteredPin) {

    if (!pin.equals(enteredPin)) {
        return false;
    }

    if (amount <= 0 || amount > balance) {
        return false;
    }

    if (withdrawnToday + amount > DAILY_LIMIT) {
        return false;
    }

    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;

    return true;
}

public boolean transfer(double amount, String enteredPin,
MomoWallet receiver) {

if (receiver == null || receiver == this) {
    return false;
}

if (!withdraw(amount, enteredPin)) {
    return false;
}

receiver.deposit(amount);

return true;
}

public boolean changePin(String oldPin, String newPin) {

    if (!pin.equals(oldPin)) {
        return false;
    }

    if (newPin == null || !newPin.matches("\\d{4}")) {
        return false;
    }

    if (pin.equals(newPin)) {
        return false;
    }

    pin = newPin;
    return true;
}

public String getOwnerName() {
    return ownerName;
}

public double getBalance() {
    return balance;
}

public int getTransactionCount() {
    return transactionCount;
}

public double getWithdrawnToday() {
    return withdrawnToday;
}

public String getMaskedPhone() {
return phoneNumber.substring(0, 3) + "****" +
phoneNumber.substring(7);
}


@Override
public String toString() {
return ownerName + " (" + getMaskedPhone() +
"): GHS " + String.format("%.2f", balance);
}
}

