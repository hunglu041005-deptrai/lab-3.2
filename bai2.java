package lab3.pkg2;

import java.util.Scanner;

public class bai2 {
    double length, width;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chiều dài: ");
        length = sc.nextDouble();
        System.out.print("Nhập chiều rộng: ");
        width = sc.nextDouble();
    }

    double getArea() {
        return length * width;
    }

    double getPerimeter() {
        return 2 * (length + width);
    }

    void display() {
        System.out.println("Length: " + length + " - Width: " + width);
    }
}
