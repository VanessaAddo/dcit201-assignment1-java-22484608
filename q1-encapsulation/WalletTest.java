// Addo Vanessa Naa Adoley 22484608 Question: Q1 - Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet adlin = new MoMoWallet("Adlin Ackah", "0556098452", "3119");
        MoMoWallet nana = new MoMoWallet("Nana Boateng", "0213409877", "9253");

        System.out.println("Valid deposit (5000): " + adlin.deposit(5000));
        System.out.println("Invalid deposit (-30): " + adlin.deposit(-30));

        System.out.println("Withdraw wrong PIN: " + adlin.withdraw(200, "9226"));

        System.out.println("Withdraw 300 (valid): " + adlin.withdraw(300, "3119"));

        System.out.println("Transfer 2000 to Nana: " + adlin.transfer(nana, 2000, "3119"));

        System.out.println("Withdraw 99999 (too big): " + adlin.withdraw(99999, "3119"));

        System.out.println("Withdraw 3000 (breaks daily limit): " + adlin.withdraw(3000, "3119"));

        System.out.println("Change PIN (valid): " + adlin.changePin("3119", "5902"));
        System.out.println("Withdraw with new PIN (100): " + adlin.withdraw(100, "5902"));

        try {
            new MoMoWallet("Fiifi", "90245", "1225");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println(adlin + " | Transactions: " + adlin.getTransactionCount());
        System.out.println(nana + " | Transactions: " + nana.getTransactionCount());
    }
}