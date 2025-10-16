package InheritencePractice;

public class Program4 {
    public static void main(String[] args) {
        Car car = new Car();
        car.drive();
    }
}

class Vehicle{

    void drive(){
        System.out.println("Ready to drive");
    }
}

class Car{

    void drive(){
        System.out.println("Repairing a Car");
    }
}
