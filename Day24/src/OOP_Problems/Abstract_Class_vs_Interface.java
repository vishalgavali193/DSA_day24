package OOP_Problems;

interface Electric {
    void chargeBattery();
}

abstract class Vehicle {

    protected String brand;
    protected int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public void start() {
        System.out.println(brand + " vehicle started");
    }

    public void stop() {
        System.out.println(brand + " vehicle stopped");
    }

    public abstract void showType();
}

class Car extends Vehicle {

    public Car(String brand, int speed) {
        super(brand, speed);
    }

    public void showType() {
        System.out.println("This is a petrol car");
    }
}
class ElectricCar extends Vehicle implements Electric {

    public ElectricCar(String brand, int speed) {
        super(brand, speed);
    }

    public void showType() {
        System.out.println("This is an electric car");
    }

    public void chargeBattery() {
        System.out.println("Battery is charging...");
    }
}



public class Abstract_Class_vs_Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c1 = new Car("Toyota", 80);
        c1.start();
        c1.showType();
        c1.stop();

        System.out.println();

        ElectricCar e1 = new ElectricCar("Tesla", 100);
        e1.start();
        e1.showType();
        e1.chargeBattery();

	}

}
