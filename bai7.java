package lab3.pkg2;

public class bai7 {
    String brand;
    String model;
    int speed;

    bai7(int speed) {
        this.speed = speed;
    }

    void accelerate(int value) {
        speed += value;
    }

    void brake(int value) {
        speed -= value;
        if (speed < 0) {
            speed = 0;
        }
    }

    void displayStatus() {
        System.out.println("Model: " + model + " - Speed: " + speed);
    }

    boolean isOverSpeed() {
        return speed > 100;
    }
}
