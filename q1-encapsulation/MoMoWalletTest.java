//SCOTT BLESSING YAWSON
//22460965
//QUESTION 1 SOLUTION

public class MoMoWalletTest {
    public static void main(String[] args) {
    MoMoWallet Wallet1 = new MoMoWallet("Scott", "0245124356", "2000");
    MoMoWallet Wallet2 = new MoMoWallet("Blessing", "0509783222", "1234");

    System.out.println(Wallet1);
    System.out.println(Wallet2);


    Wallet1.deposit(150.00);
    System.out.println("You have deposited GHS 150.00");
    System.out.println(Wallet1);

    Wallet1.deposit(-10.00);
    System.out.println("You have attempted to deposit GHS -10.00");
    System.out.println(Wallet1);


    System.out.println("Withdrawal Successful: " + Wallet1.withdraw(200.00,"2000"));
    System.out.println("Withdrawal Successful: " + Wallet1.withdraw(200.00,"2001"));

    System.out.println("Transfer successful: " + Wallet1.transfer(Wallet2, 100.00, "1234"));


    System.out.println("Withdrawal successful: " + Wallet1.withdraw(10600.00, "1234"));
    System.out.println("Withdrawal successful: "+ Wallet1.withdraw(1200.00, "1234"));

    System.out.println("PIN changed successfully: "+ Wallet1.changePin("1234", "4321"));

    try {
        MoMoWallet Wallet3 = new MoMoWallet(
                "John", "12345", "1111");
    } catch (IllegalArgumentException e) {
        System.out.println("Exception caught: " + e.getMessage());
    }

    System.out.println("\n===== FINAL WALLET DETAILS =====");

    System.out.println(Wallet1);
    System.out.println(Wallet2);


    System.out.println("\n===== TRANSACTION COUNTS =====");

    System.out.println("Ama's transactions: "
            + Wallet1.getTransactionCount());

    System.out.println("Kofi's transactions: "
            + Wallet2.getTransactionCount());

}
}
