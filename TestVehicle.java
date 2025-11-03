
package Abstraction;


abstract class Vehicle{
    public abstract void startEngine();
    public abstract void stopEngine();
    
}

class Car extends Vehicle{
    @Override
    public void startEngine(){
        System.out.println("Car: engine starting--");
    }
    @Override
    public void stopEngine(){
        System.out.println("Car: engine stop stopped");
    }
}

class Motorcycle extends Vehicle{
    @Override
    public void startEngine(){
        System.out.println("Motorcycle: engine starting--");
    }
    @Override
    public void stopEngine(){
        System.out.println("Motorcycle: engine stopped");
    }
    
}
public class TestVehicle {
    public static void main(String[] args){
        Car car1 = new Car();
        car1.startEngine();
        car1.stopEngine();
        
        Motorcycle motorcycle = new Motorcycle();
        motorcycle.startEngine();
        motorcycle.stopEngine();
    }
}
