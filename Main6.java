package lab3.pkg2;

public class Main6 {
    public static void main(String[] args) {
        bai6 p = new bai6();

        p.input();
        p.display();

        System.out.println("Tổng tiền: " + p.getTotalPrice());

        p.discount(10);
        System.out.println("Sau khi giảm giá 10%:");
        p.display();
    }
}
