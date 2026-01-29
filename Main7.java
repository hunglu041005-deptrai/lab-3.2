package lab3.pkg2;

public class Main7 {
    public static void main(String[] args) {
        bai7 car = new bai7(50);

        car.model = "Toyota";
        car.accelerate(60);
        car.brake(10);

        car.displayStatus();

        if (car.isOverSpeed()) {
            System.out.println("Xe dang vuot qua toc đo cho phep");
        }
    }
}
