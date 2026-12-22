class Car {
    String name;
    int speed;

    Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    void display() {
        System.out.println("Car = " + name + ", Speed = " + speed);
    }
}

public class testCar {
    public static void main(String[] args) {
        Car c1 = new Car("Swift", 160);
        Car c2 = new Car("Creta", 180);

        c1.display();
        c2.display();
    }
}