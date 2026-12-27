// Name: Essar Jehu | ID: 22479983 | Q1: Encapsulation
public class MomoWallet {
    public static final double DAILY_LIMIT = 5000.0;   
    private final String phoneNumber;
    private String ownerName;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MomoWallet(String ownerName, String phoneNumber, String pin) {
        if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance
                || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MomoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        
        if (!this.withdraw(amount, pin)) {
            return false;
        }
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    public String toString() {
        return String.format("%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }


    private boolean isValidPhone(String phone) {
        if (phone == null || phone.length() != 10 || phone.charAt(0) != '0') {
            return false;
        }
        for (char c : phone.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    private boolean isValidPin(String code) {
        if (code == null || code.length() != 4) {
            return false;
        }
        for (char c : code.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

}
