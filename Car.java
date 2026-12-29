package methods;

public class Car {

    String colour = "blue";
    int speed = 0;

    void accelerate() {
        speed = speed + 20;
    }

    void brake() {
        speed = 0;
    }

    void display() {
        System.out.println("The colour of the car is " + colour);
        System.out.println("The speed of the car is " + speed);
    }

    public static void main(String[] args) {

        Car c = new Car();

        c.display();

        c.accelerate();
        c.display();

        c.brake();
        c.display();
    }
}