package lab3.pkg2;

import java.util.Scanner;

public class bai6 {
    int id;
    String name;
    double price;
    int quantity;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập tên sản phẩm: ");
        name = sc.nextLine();

        System.out.print("Nhập giá: ");
        price = sc.nextDouble();

        System.out.print("Nhập số lượng: ");
        quantity = sc.nextInt();
    }

    double getTotalPrice() {
        return price * quantity;
    }

    void discount(double percent) {
        price = price - price * percent / 100;
    }

    void display() {
        System.out.println(
            "ID: " + id +
            " - Name: " + name +
            " - Price: " + price +
            " - Quantity: " + quantity
        );
    }
}
