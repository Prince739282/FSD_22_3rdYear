class Car {
    String name;
    int speed;
    int fuel;
    boolean isOn;

    // constructor: a new car is off and not moving
    Car(String name, int fuel) {
        this.name = name;
        this.fuel = fuel;
        this.speed = 0;
        this.isOn = false;
    }

    void start() {
        isOn = true;
        System.out.println(name + " started");
    }

    void stop() {
        isOn = false;
        speed = 0;
        System.out.println(name + " stopped");
    }

    void accelerate(int amount) {
        if (isOn == false) {
            System.out.println("Start " + name + " first");
        } else if (fuel <= 0) {
            System.out.println(name + " has no fuel");
        } else {
            speed = speed + amount;
            if (speed > 180) {
                speed = 180;
                System.out.println(name + " reached max speed");
            }
            System.out.println(name + " speed = " + speed);
        }
    }

    void brake(int amount) {
        speed = speed - amount;
        if (speed < 0) {
            speed = 0;
        }
        System.out.println(name + " speed = " + speed);
    }

    void refuel(int litres) {
        fuel = fuel + litres;
        System.out.println(name + " fuel = " + fuel + " litres");
    }

    boolean isMoving() {
        return speed > 0;
    }

    void display() {
        System.out.println("Car = " + name + ", Speed = " + speed
                + ", Fuel = " + fuel + " litres, Running = " + isOn);
    }
}

// New class: a Driver who can drive a Car
class Driver {
    String name;

    Driver(String name) {
        this.name = name;
    }

    void drive(Car car) {
        System.out.println(name + " is driving " + car.name);
        car.start();
        car.accelerate(50);
    }
}

// New class: a Garage that keeps many cars
class Garage {
    String name;
    Car[] cars;

    Garage(String name, Car[] cars) {
        this.name = name;
        this.cars = cars;
    }

    void showCars() {
        System.out.println("Garage = " + name);
        for (int i = 0; i < cars.length; i++) {
            cars[i].display();
        }
    }

    int countRunning() {
        int count = 0;
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].isOn) {
                count++;
            }
        }
        return count;
    }
}

// New class: a Mechanic who can fill fuel in a Car
class Mechanic {
    String name;

    Mechanic(String name) {
        this.name = name;
    }

    void fillTank(Car car) {
        System.out.println(name + " is filling " + car.name);
        car.refuel(20);
    }
}

public class testCar {
    public static void main(String[] args) {
        Car c1 = new Car("Swift", 40);
        Car c2 = new Car("Creta", 50);

        // c1: start, speed up, slow down
        c1.start();
        c1.accelerate(60);
        c1.accelerate(50);
        c1.accelerate(100);     // goes over 180, so it is limited
        c1.brake(30);
        c1.display();
        System.out.println("Swift moving? " + c1.isMoving());
        c1.stop();
        c1.display();
        System.out.println("Swift moving? " + c1.isMoving());

        // c2: tries to accelerate without starting
        c2.accelerate(40);
        c2.display();

        // c2: add fuel
        c2.refuel(10);
        c2.display();

        // c3: has no fuel, so it cannot move
        Car c3 = new Car("Nexon", 0);
        c3.start();
        c3.accelerate(30);
        c3.display();

        // Driver drives c2
        Driver d1 = new Driver("Rahul");
        d1.drive(c2);
        c2.display();

        // Garage keeps all three cars
        Garage g1 = new Garage("City Garage", new Car[]{c1, c2, c3});
        g1.showCars();
        System.out.println("Cars running = " + g1.countRunning());

        // Mechanic fills fuel in c3
        Mechanic m1 = new Mechanic("Suresh");
        m1.fillTank(c3);
        c3.display();
    }
}