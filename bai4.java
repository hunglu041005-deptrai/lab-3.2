package lab3.pkg2;

import java.util.Scanner;

public class bai4 {
    double radius;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập bán kính: ");
        radius = sc.nextDouble();
    }

    double getArea() {
        return Math.PI * radius * radius;
    }

    double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    boolean isBigCircle() {
        return getArea() > 100;
    }
}
