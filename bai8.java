package lab3.pkg2;

import java.util.Scanner;

public class bai8 {
    String title;
    String author;
    double price;
    int year;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap tieu de sach: ");
        title = sc.nextLine();

        System.out.print("Nhap tac gia: ");
        author = sc.nextLine();

        System.out.print("Nhap gia: ");
        price = sc.nextDouble();

        System.out.print("Nhap nam xuat ban: ");
        year = sc.nextInt();
    }

    void display() {
        System.out.println(
            "Title: " + title +
            " - Author: " + author +
            " - Price: " + price +
            " - Year: " + year
        );
    }

    boolean isExpensive() {
        return price > 200000;
    }

    boolean isOldBook() {
        return year < 2015;
    }
}
