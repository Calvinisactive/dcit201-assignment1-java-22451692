public class WalletTest {

public static void main(String[] args) {

    MomoWallet wallet1 =
            new MomoWallet("John Mensah", "0241234567", "1234");

    MomoWallet wallet2 =
            new MomoWallet("Mary Smith", "0551234567", "5678");

    System.out.println("INITIAL WALLETS");
    System.out.println(wallet1);
    System.out.println(wallet2);

    System.out.println("\nVALID DEPOSIT");
    System.out.println(wallet1.deposit(2000));

    System.out.println("\nINVALID DEPOSIT");
    System.out.println(wallet1.deposit(0));

    System.out.println("\nSUCCESSFUL WITHDRAWAL");
    System.out.println(wallet1.withdraw(500, "1234"));

    System.out.println("\nWRONG PIN");
    System.out.println(wallet1.withdraw(200, "9999"));

    System.out.println("\nSUCCESSFUL TRANSFER");
    System.out.println(wallet1.transfer(300, "1234", wallet2));


     System.out.println("\nWITHDRAWAL ABOVE BALANCE");
    System.out.println(wallet1.withdraw(5000, "1234"));

    System.out.println("\nCHANGE PIN");
    System.out.println(wallet1.changePin("1234", "4321"));

     System.out.println("\nDAILY LIMIT TEST");

    MomoWallet limitWallet =
            new MomoWallet("Peter", "0201234567", "1111");

    limitWallet.deposit(6000);

    System.out.println(limitWallet.withdraw(3000, "1111"));

    System.out.println("Exceed daily limit:");
    System.out.println(limitWallet.withdraw(2500, "1111"));

    System.out.println("\nINVALID PHONE NUMBER TEST");

    try {
        MomoWallet invalid =
                new MomoWallet("Test", "12345", "1234");
       System.out.println(invalid);
    } catch (IllegalArgumentException e) {
        System.out.println("Invalid phone number caught: "
                + e.getMessage());
    }

    System.out.println("\nFINAL WALLET DETAILS");
    System.out.println(wallet1);
    System.out.println(wallet2);

    System.out.println("\nTRANSACTION COUNTS");
    System.out.println("John: " + wallet1.getTransactionCount());
    System.out.println("Mary: " + wallet2.getTransactionCount());
}
}
