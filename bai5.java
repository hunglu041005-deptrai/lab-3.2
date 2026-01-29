package lab3.pkg2;

public class bai5 {
    String accountNumber;
    String ownerName;
    double balance;

    bai5(String acc, String owner, double bal) {
        accountNumber = acc;
        ownerName = owner;
        balance = bal;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Không đủ tiền để rút");
        }
    }

    double checkBalance() {
        return balance;
    }

    void display() {
        System.out.println(
            "STK: " + accountNumber +
            " - Chủ TK: " + ownerName +
            " - Số dư: " + balance
        );
    }
}
