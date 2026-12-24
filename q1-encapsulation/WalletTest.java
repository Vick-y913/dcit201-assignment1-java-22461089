// Name: Adzinyo Victoria
// Student ID: 22461089
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("Valid deposit of 8000: " + ama.deposit(8000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("Invalid deposit of 0: " + ama.deposit(0));
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 0: " + ama.withdraw(0, "1234"));
        System.out.println("Withdraw 1000 with correct PIN: " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer 800 to Kofi: " + ama.transfer(kofi, 800, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Kofi withdraws 2000 (more than balance): " + kofi.withdraw(2000, "4321"));
        // Ama has already used 1800 of the 5000 limit and still has 6200
        System.out.println("Withdraw 3500 (breaks daily limit): " + ama.withdraw(3500, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN to 12ab: " + ama.changePin("1234", "12ab"));
        System.out.println("Change PIN to 5678: " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with old PIN: " + ama.withdraw(10, "1234"));
        System.out.println("Withdraw with new PIN: " + ama.withdraw(10, "5678"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0201112222", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Ama's phone: " + ama.getMaskedPhone()
                + ", transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}
