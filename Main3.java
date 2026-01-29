package lab3.pkg2;

public class Main3 {
    public static void main(String[] args) {
        bai3 e = new bai3();

        e.input();
        e.display();

        double tax = e.calculateTax();
        if (tax == 0) {
            System.out.println("Không phải đóng thuế");
        } else {
            System.out.println("Thuế phải đóng: " + tax);
        }
    }
}
