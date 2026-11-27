package Abstraction;

interface Animal {

    int age = 20;   //by default it is- static & final 

    void sound();
}

class Dog implements Animal {

    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}

class Cat implements Animal {

    @Override
    public void sound() {
        System.out.println("Cat meows");
    }
}

public class Interface {
    public static void main(String[] args) {

        Animal obj;

        obj = new Dog();
        obj.sound();

        obj = new Cat();
        obj.sound();
    }
}
