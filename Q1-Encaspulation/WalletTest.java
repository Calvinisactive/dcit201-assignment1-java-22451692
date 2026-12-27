public class WalletTest {

public static void main(String[] args) {

    MomoWallet wallet1 =
            new MomoWallet("John Mensah", "0241234567", "1234");

    MomoWallet wallet2 =
            new MomoWallet("Mary Smith", "0551234567", "5678");

    System.out.println("INITIAL WALLETS");
    System.out.println(wallet1);
    System.out.println(wallet2);


}
}