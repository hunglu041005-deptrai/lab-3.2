package lab3.pkg2;

import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        bai5 acc = new bai5("123456", "Nguyễn Văn A", 5000000);
        acc.display();

        System.out.print("Nhập số tiền nạp: ");
        double deposit = sc.nextDouble();
        acc.deposit(deposit);
        System.out.println("Số dư sau khi nạp: " + acc.checkBalance());

        System.out.print("Nhập số tiền rút: ");
        double withdraw = sc.nextDouble();
        acc.withdraw(withdraw);
        System.out.println("Số dư hiện tại: " + acc.checkBalance());
    }
}
