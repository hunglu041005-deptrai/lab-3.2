package lab3.pkg2;

public class Main4 {
    public static void main(String[] args) {
        bai4 c = new bai4();

        c.input();
        System.out.println("Diện tích: " + c.getArea());
        System.out.println("Chu vi: " + c.getPerimeter());

        if (c.isBigCircle()) {
            System.out.println("Hình tròn lớn");
        } else {
            System.out.println("Hình tròn nhỏ");
        }
    }
}
