package Abstraction;

abstract class Car {    // Abstract class

    public abstract void drive();
    public abstract void fly();

    public void playMusic() {
        System.out.println("Playing music..");
    }
}

abstract class WagonR extends Car {     //Abstract class

    @Override
    public void drive() {
        System.out.println("Driving..");
    }
}

class UpdatedWagonR extends WagonR {    //Concrete class 
    
    @Override
    public void fly() {
        System.out.println("Flying..");
    }
}

public class AbstractClass {
    public static void main(String[] args) {

        Car c1 = new UpdatedWagonR();
        c1.drive();
        c1.playMusic();
        c1.fly();
    }
    
}
