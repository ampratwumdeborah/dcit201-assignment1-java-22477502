// Ampratwum Deborah Serwaa | 22477502| Q1-encapsulation

public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet serwaa = new MoMoWallet("Serwaa", "0241234567", "1234");
        MoMoWallet deborah = new MoMoWallet("Deborah", "0209876543", "5678");

        System.out.println("--- Deposits ---");
        show("Serwaa deposits 8000", serwaa.deposit(8000));
        show("Serwaa deposits -50", serwaa.deposit(-50));

        System.out.println("--- Withdrawals and transfer ---");
        show("Serwaa withdraws 100 with wrong PIN", serwaa.withdraw(100, "0000"));
        show("Serwaa withdraws 1000", serwaa.withdraw(1000, "1234"));
        show("Serwaa sends Deborah 500", serwaa.transfer(deborah, 500, "1234"));
        show("Serwaa sends to her own wallet", serwaa.transfer(serwaa, 100, "1234"));
        show("Serwaa sends to null", serwaa.transfer(null, 100, "1234"));
        show("Deborah withdraws 900 (more than balance)", deborah.withdraw(900, "5678"));
        show("Serwaa withdraws 4000 (breaks daily limit)", serwaa.withdraw(4000, "1234"));

        System.out.println("--- PIN change ---");
        show("Deborah changes PIN with wrong old PIN", deborah.changePin("0000", "4321"));
        show("Deborah changes PIN to 4321", deborah.changePin("5678", "4321"));

        System.out.println("--- Invalid phone number ---");
        try {
            new MoMoWallet("David", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("--- Final wallets ---");
        System.out.println(serwaa);
        System.out.println(deborah);
    }

    private static void show(String action, boolean success) {
        System.out.println(action + ": " + (success ? "SUCCESS" : "REJECTED"));
    }
}