// Name: Osei Derrick Mensah
// Student ID: 22484814
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(2000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 50, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 50, "1234"));
        System.out.println("More than balance: " + ama.withdraw(5000, "1234"));

        ama.deposit(6000);
        System.out.println("Breaks daily limit: " + ama.withdraw(4500, "1234"));

        System.out.println("PIN change with wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("PIN change with bad new PIN: " + ama.changePin("1234", "12"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Withdrawal with old PIN: " + ama.withdraw(100, "1234"));
        System.out.println("Withdrawal with new PIN: " + ama.withdraw(100, "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            new MoMoWallet("Bad PIN", "0241234567", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Name: " + ama.getOwnerName());
        System.out.println("Phone: " + ama.getPhoneNumber());
        System.out.println("Balance: " + ama.getBalance());
        System.out.println("Transactions: " + ama.getTransactionCount());

        System.out.println(ama);
        System.out.println(kofi);
    }
}