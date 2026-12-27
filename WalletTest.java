public class WalletTest {
    public static void main(String[] args) {
        MomoWallet naa = new MomoWallet("Naa Adai", "0550007033", "1986");
        MomoWallet yaw = new MomoWallet("Yaw Boateng", "0204894026", "2005");

        System.out.println("Valid deposit: " + naa.deposit(2000.0));
        System.out.println("Invalid deposit: " + naa.deposit(-50.0));
        System.out.println("Wrong PIN withdraw: " + naa.withdraw(200.0, "0000"));
        System.out.println("Valid withdraw: " + naa.withdraw(300.0, "1986"));
        System.out.println("Transfer Naa to Yaw: " + naa.transfer(yaw, 500.0, "1986"));
        System.out.println("Withdraw > balance: " + naa.withdraw(5000.0, "1986"));

        naa.deposit(6000.0);
        System.out.println("Break daily limit: " + naa.withdraw(4500.0, "1986"));

        System.out.println("Change PIN: " + naa.changePin("1986", "0359"));

        try {
            new MomoWallet("Kofi", "12045", "1111");
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid phone caught: " + ex.getMessage());
        }

        System.out.println(naa);
        System.out.println(yaw);
    }

}
