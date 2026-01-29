package lab3.pkg2;

import java.util.Scanner;

public class bai3 {
    int id;
    String name;
    double salary;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập tên: ");
        name = sc.nextLine();

        System.out.print("Nhập lương: ");
        salary = sc.nextDouble();
    }

    void display() {
        System.out.println("ID: " + id + " - Name: " + name + " - Salary: " + salary);
    }

    double calculateTax() {
        if (salary > 10000000)
            return salary * 0.1;
        return 0;
    }
}
